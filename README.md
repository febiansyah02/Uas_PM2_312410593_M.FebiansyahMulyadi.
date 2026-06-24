# Aplikasi Konverter Suhu Berbasis AI Voice 

Aplikasi Android cerdas berbasis Java yang dirancang sebagai media pembelajaran interaktif untuk konversi satuan suhu secara instan dan akurat. Mengusung konsep **Minimalist & All-in-One Design**, aplikasi ini menyederhanakan antarmuka pengguna agar proses konversi tidak rumit dan ramah pengguna (*user-friendly*).

---

## Fitur Utama

* **Smart All-in-One Converter:** Mendukung konversi 4 satuan suhu sekaligus (Celsius, Fahrenheit, Reamur, Kelvin) hanya dalam satu halaman terintegrasi dengan memanfaatkan komponen *Spinner*.
* **Real-time Typing Delay (Handler):** Fitur cerdas yang memberikan jeda (delay) 1,5 detik setelah mengetik sebelum kalkulasi otomatis berjalan, mencegah sistem membaca data terlalu cepat saat input belum selesai.
* **AI Text-to-Speech (TTS):** Mengeluarkan output suara otomatis berupa pelafalan hasil konversi dalam bahasa Indonesia yang fasih.
* **Fitur Repeat Voice:** Menyediakan tombol khusus di bawah hasil untuk memicu pengulangan suara AI apabila pengguna ingin mendengar kembali pelafalan hasil konversi.

---

## Tampilan Antarmuka (UI/UX)

Desain aplikasi ini dirancang bersih dengan kontras warna yang nyaman di mata pengguna.
## Splash Screen
Halaman awal saat aplikasi dibuka, menampilkan identitas **Logo TX**, teks sambutan interaktif, serta lambang daerah **Kota Patriot** sebagai basis identitas wilayah aplikasi.

<img width="412" height="917" alt="Android Compact - 3" src="https://github.com/user-attachments/assets/c79fc23e-4a3e-45b3-8bf7-3e02dbebd675" />

### Halaman Utama (Main Dashboard)
Halaman depan yang minimalist, menyisakan satu tombol navigasi utama untuk langsung menuju fitur konversi cerdas dan penempatan brand logo di bagian bawah layar (*fixed footer*).

<img width="412" height="917" alt="Android Compact - 4" src="https://github.com/user-attachments/assets/6f3db068-ac3e-44be-bdfc-872a488c241c" />


### Halaman Konverter (Smart Converter Room)
Tampilan input dengan kotak teks dinamis (angka masukan berwarna putih agar kontras dengan latar belakang komponen) serta penempatan tombol ikon mikrofon (*Repeat Voice*) yang interaktif.

<img width="412" height="917" alt="Android Compact - 5" src="https://github.com/user-attachments/assets/1b901b2f-452d-4e13-8403-d7cc9c861f50" />

### Tentang Aplikasi (About Page)
Halaman dokumentasi resmi yang memuat informasi versi aplikasi, nama pengembang (**M. Febiansyah Mulyadi**), deskripsi tujuan pembuatan aplikasi, daftar fitur utama, serta *branding footer* Logo TX yang besar di bagian bawah.

<img width="412" height="917" alt="Android Compact - 10" src="https://github.com/user-attachments/assets/79a100a4-f28d-42a3-9d98-80a1a712b776" />

---

## Arsitektur Teknologi & Library

* **Bahasa Pemrograman:** Java
* **Framework UI:** XML (ConstraintLayout & RelativeLayout)
* **AI Engine:** `android.speech.tts.TextToSpeech`
* **Threading Control:** `android.os.Handler` & `android.os.Looper`
* **Project Management:** Dikembangkan secara terstruktur menggunakan platform **ClickUp** dengan metodologi *Agile/Sprint*.

---

## Struktur Project Java

```text
com.febi.konvertersuhu
│
├── MainActivity.java           # Gerbang utama aplikasi (Minimalist Menu)
├── SmartConverterActivity.java # Pusat logika konversi, Handler, dan engine TTS Voice
├── AboutActivity.java          # Halaman informasi developer
└── Converter.java              # Kelas model pendukung data
```
Rumus Konversi yang Diterapkan

Aplikasi ini menggunakan logika jembatan konversi, di mana satuan asal diubah terlebih dahulu ke Celsius, kemudian dikonversikan ke satuan tujuan secara presisi:

-Celsius ($C$)

-Fahrenheit ($F$): $F = (C \times \frac{9}{5}) + 32$

-Reamur ($R$): $R = C \times 0.8$

-Kelvin ($K$): $K = C + 273.15$
