package com.febi.konvertersuhu;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.tts.TextToSpeech;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class SmartConverterActivity extends AppCompatActivity {

    private EditText inputSuhu;
    private TextView textResult;
    private Spinner spinnerAsal, spinnerTujuan;
    private TextToSpeech mTTS;

    // Perbaikan: Gunakan Looper.getMainLooper() agar Handler berjalan stabil di thread utama
    private final Handler handler = new Handler(Looper.getMainLooper());
    private Runnable runnable;
    private String lastMessage = "";

    private final String[] daftarSuhu = {"Celcius", "Fahrenheit", "Reamur", "Kelvin"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_smart_converter);

        inputSuhu = findViewById(R.id.edit_text_input);
        textResult = findViewById(R.id.text_view_result);
        spinnerAsal = findViewById(R.id.spinner_asal);
        spinnerTujuan = findViewById(R.id.spinner_tujuan);

        // Perbaikan: Menggunakan layout spinner bawaan yang teksnya hitam (simple_spinner_dropdown_item)
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, daftarSuhu);
        spinnerAsal.setAdapter(adapter);
        spinnerTujuan.setAdapter(adapter);

        // Inisialisasi AI Suara (TTS)
        mTTS = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS && mTTS != null) {
                int result = mTTS.setLanguage(new Locale("id", "ID"));
                if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    Toast.makeText(SmartConverterActivity.this, "Bahasa Indonesia tidak didukung di HP ini", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Deteksi perubahan teks input
        inputSuhu.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if (runnable != null) {
                    handler.removeCallbacks(runnable);
                }
            }
            @Override
            public void afterTextChanged(Editable s) {
                runnable = () -> hitungSuhu();
                handler.postDelayed(runnable, 1500); // Jeda 1.5 detik
            }
        });

        // Deteksi perubahan pilihan pada Spinner
        spinnerAsal.setOnItemSelectedListener(new ActionSpinner());
        spinnerTujuan.setOnItemSelectedListener(new ActionSpinner());
    }

    private void hitungSuhu() {
        String val = inputSuhu.getText().toString().trim();
        if (val.isEmpty()) {
            textResult.setText("Hasil: 0");
            lastMessage = "";
            return;
        }

        try {
            double angka = Double.parseDouble(val);

            // Pengaman jika item belum terpilih
            if (spinnerAsal.getSelectedItem() == null || spinnerTujuan.getSelectedItem() == null) return;

            String dari = spinnerAsal.getSelectedItem().toString();
            String ke = spinnerTujuan.getSelectedItem().toString();

            // KODE PERHITUNGAN MATEMATIKA
            double celcius = 0;
            if (dari.equals("Celcius")) celcius = angka;
            else if (dari.equals("Fahrenheit")) celcius = (angka - 32) * 5 / 9;
            else if (dari.equals("Reamur")) celcius = angka / 1.25; // Koreksi: Reamur ke Celcius adalah dibagi 1.25 atau dikali 5/4
            else if (dari.equals("Kelvin")) celcius = angka - 273.15;

            double hasil = 0;
            if (ke.equals("Celcius")) hasil = celcius;
            else if (ke.equals("Fahrenheit")) hasil = (celcius * 9 / 5) + 32;
            else if (ke.equals("Reamur")) hasil = celcius * 0.8;
            else if (ke.equals("Kelvin")) hasil = celcius + 273.15;

            String hasilAkhir = String.format(Locale.US, "%.2f", hasil);
            textResult.setText("Hasil: " + hasilAkhir + " " + ke);

            // Simpan teks narasi untuk suara
            lastMessage = "Hasil konversinya adalah " + hasilAkhir + " derajat " + ke;

            // AI Bicara otomatis
            if (mTTS != null) {
                mTTS.speak(lastMessage, TextToSpeech.QUEUE_FLUSH, null, null);
            }

        } catch (NumberFormatException e) {
            textResult.setText("Input tidak valid");
        }
    }

    // Fungsi untuk tombol Ulangi Suara AI
    public void repeatVoice(View view) {
        if (!lastMessage.isEmpty() && mTTS != null) {
            mTTS.speak(lastMessage, TextToSpeech.QUEUE_FLUSH, null, null);
        } else {
            Toast.makeText(this, "Masukkan angka terlebih dahulu", Toast.LENGTH_SHORT).show();
        }
    }

    class ActionSpinner implements AdapterView.OnItemSelectedListener {
        @Override
        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
            hitungSuhu();
        }
        @Override
        public void onNothingSelected(AdapterView<?> parent) {}
    }

    // Fungsi tombol kembali
    public void onBackPressed(View view) {
        getOnBackPressedDispatcher().onBackPressed(); // Menggunakan fungsi back modern Android
    }

    @Override
    protected void onDestroy() {
        if (runnable != null) {
            handler.removeCallbacks(runnable); // Bersihkan antrean handler agar tidak bocor (memory leak)
        }
        if (mTTS != null) {
            mTTS.stop();
            mTTS.shutdown();
        }
        super.onDestroy();
    }
}