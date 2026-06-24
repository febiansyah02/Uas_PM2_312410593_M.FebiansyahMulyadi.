package com.febi.konvertersuhu;

import android.os.Bundle;
import android.os.Handler;
import android.speech.tts.TextToSpeech;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Locale;

public class CtoFActivity extends AppCompatActivity {

    private EditText inputSuhu;
    private TextToSpeech mTTS;
    private Handler handler = new Handler();
    private Runnable runnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ctof);

        // Inisialisasi ID sesuai XML (image_e2c260.jpg)
        inputSuhu = findViewById(R.id.edit_text_input);

        // 1. Inisialisasi AI Text-to-Speech
        mTTS = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                mTTS.setLanguage(new Locale("id", "ID")); // Bahasa Indonesia
            }
        });

        // 2. Logika Real-time dengan Jeda agar tidak pusing
        inputSuhu.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                handler.removeCallbacks(runnable); // Hapus antrean hitung sebelumnya
            }

            @Override
            public void afterTextChanged(Editable s) {
                // Tunggu 1,5 detik setelah berhenti mengetik baru diproses
                runnable = () -> eksekusiKonversi(s.toString());
                handler.postDelayed(runnable, 1500);
            }
        });
    }

    private void eksekusiKonversi(String input) {
        if (!input.isEmpty()) {
            try {
                double celcius = Double.parseDouble(input);
                double fahrenheit = (celcius * 9 / 5) + 32;

                String hasilTeks = String.format(Locale.US, "%.2f", fahrenheit);
                String pesan = "Hasil konversinya adalah " + hasilTeks + " derajat Fahrenheit";

                // Munculkan notifikasi teks
                Toast.makeText(this, hasilTeks + " °F", Toast.LENGTH_SHORT).show();

                // 3. AI Membacakan Hasilnya
                mTTS.speak(pesan, TextToSpeech.QUEUE_FLUSH, null, null);

            } catch (NumberFormatException e) {
                // Mencegah crash jika input salah
            }
        }
    }

    // Fungsi tombol kembali (icon_back di XML)
    public void onBackPressed(View view) {
        finish();
    }

    // Fungsi tombol konversi manual (jika ingin diklik)
    public void convertTemperature(View view) {
        eksekusiKonversi(inputSuhu.getText().toString());
    }

    @Override
    protected void onDestroy() {
        if (mTTS != null) {
            mTTS.stop();
            mTTS.shutdown();
        }
        super.onDestroy();
    }
}