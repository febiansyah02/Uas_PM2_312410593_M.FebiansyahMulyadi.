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

public class FtoCActivity extends AppCompatActivity {

    private EditText inputSuhu;
    private TextToSpeech mTTS;
    private Handler handler = new Handler();
    private Runnable runnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ftoc); // Pastikan nama layout XML-nya benar

        // Inisialisasi ID (Pastikan di XML fahrenheit ID-nya juga edit_text_input atau sesuaikan)
        inputSuhu = findViewById(R.id.edit_text_input);

        // 1. Inisialisasi AI Text-to-Speech
        mTTS = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                mTTS.setLanguage(new Locale("id", "ID"));
            }
        });

        // 2. Logika Real-time dengan Jeda 1.5 detik
        if (inputSuhu != null) {
            inputSuhu.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    handler.removeCallbacks(runnable);
                }

                @Override
                public void afterTextChanged(Editable s) {
                    runnable = () -> eksekusiKonversi(s.toString());
                    handler.postDelayed(runnable, 1500);
                }
            });
        }
    }

    private void eksekusiKonversi(String input) {
        if (!input.isEmpty()) {
            try {
                double fahrenheit = Double.parseDouble(input);
                // Rumus Fahrenheit ke Celsius: (F - 32) * 5/9
                double celcius = (fahrenheit - 32) * 5 / 9;

                String hasilTeks = String.format(Locale.US, "%.2f", celcius);
                String pesan = "Hasil konversinya adalah " + hasilTeks + " derajat Celsius";

                Toast.makeText(this, hasilTeks + " °C", Toast.LENGTH_SHORT).show();

                // 3. AI Membacakan Hasilnya
                mTTS.speak(pesan, TextToSpeech.QUEUE_FLUSH, null, null);

            } catch (NumberFormatException e) {
                // Mencegah crash
            }
        }
    }

    // Fungsi tombol back sesuai XML
    public void onBackPressed(View view) {
        finish();
    }

    // Fungsi tombol konversi manual (jika ada di XML)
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