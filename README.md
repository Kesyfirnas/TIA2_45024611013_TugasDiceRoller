Laporan Tugas 2 - 
Pengujian Perangkat Lunak Android Dice Roller
Mata Kuliah: Pengembangan Aplikasi Mobile
Nama: Kesyfi Anand
NIM: 452024611013

1. Pendahuluan
   Tugas ini bertujuan untuk mengimplementasikan pengujian pada aplikasi Dice Roller yang dibangun menggunakan Jetpack Compose. Pengujian dibagi menjadi dua bagian utama: Unit Testing untuk logika bisnis dan Instrumentation Testing untuk antarmuka pengguna (UI).
2. Struktur Direktori Pengujian
   Proyek ini menggunakan dua folder pengujian sesuai standar Android:
   •	app/src/test/: Digunakan untuk Unit Test (DiceLogicTest.kt).
   •	app/src/androidTest/: Digunakan untuk Instrumentation Test (DiceUiTest.kt).

3. Skenario Uji Mandiri (Di luar Tutorial)
   Selain mengikuti skenario dasar, saya telah menambahkan skenario uji mandiri sebagai berikut:
   A. Unit Test (Logika)
   •	Skenario: rollDice_isWithinRange
   •	Penjelasan: Menguji fungsi acak dadu untuk memastikan bahwa angka yang dihasilkan selalu berada dalam rentang 1 sampai 6. Pengujian ini dilakukan dengan melakukan iterasi acak dan memvalidasi hasilnya menggunakan assertTrue.
   B. UI Test (Instrumentation)
   •	Skenario: rollDice_initial_state_is_one
   •	Penjelasan: Memastikan bahwa saat aplikasi pertama kali dijalankan, gambar dadu yang ditampilkan secara default adalah angka 1. Hal ini divalidasi dengan mengecek contentDescription pada komponen Image.
5. Kesimpulan
   Seluruh komponen aplikasi, baik dari segi logika acak maupun tampilan antarmuka, telah lolos tahap pengujian dengan indikator hijau di Android Studio. Proyek telah dibersihkan menggunakan fitur Clean Project sebelum dikompresi untuk memastikan pengiriman yang optimal.


