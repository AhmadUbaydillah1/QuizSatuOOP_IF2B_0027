//1. => class yang dibutuhkan ada 4: main, kendaraan, mobil, motor.
//      class main (operator) digunakan untuk menjalankan atau mengeksekusi program yang dibuat pada class lain.
//      class kendaraan digunakan untuk membuat constructor yang akan digunakan atau diturunkan di kelas mobil dan motor.
//      class mobil digunakan untuk membuat method yang berisi fungsi atau opsi opsi layanan pada bengkel.(subclass dari kendaraan)
//      class motor digunakan untuk membuat method yang berisi fungsi atau opsi opsi layanan pada bengkel.(subclass dari kendaraan)
//
//2. => pada class induk memiliki atribut: nomorPolisi, merek, tahunProduksi, statusServis.
//      pada class turunan atributnya adalah: nomorPolisi, merek, tahunProduksi, statusServis.
//      pada subclass mobil memiliki atribut tambahan jumlahPintu dan tipeTransmisi, sedangkan pada motor memiliki atribut tambahan jenis mesin dan kapasitas tangki.
//
//3. => menggunakan penamaan yang sama persis dengan penamaan atribut. dengan menambahan (this.)
//
//4. => menjadikan atribut statusServis menjadi private, dan menggunakan setter atau getter yang kalau saat
//      kita ingin mengubah data maka kita menggunakan setter dan kalau hanya ingin menampilkan saja maka kita menggunakan getter.
//
//5. => karena dua item ini (mobil dan motor) memiliki fungsional yang sama, yang membedakan hanya dalam data tambahan
//      seperti tipeTransmisi dalam mobil dan jenisMesin pada motor.
//
//6. => public mobil(String nomorPolisi, String merek, int tahunProduksi, String statusServis, int jumlahPintu, String tipeTransmisi) {
//      super(nomorPolisi, merek, tahunProduksi, statusServis);
//      this.jumlahPintu = jumlahPintu;
//      this.tipeTransmisi = tipeTransmisi;
//
//      nomorPolisi, merek, tahunProduksi, statusServis diturunkan dari class kendaraan menggunakan super.
//      jumlahPintu dan tipeTransmisi dibuat baru karena sebelumnya belum ada, dibuat dikarenakan atribut tambahan ini
//      berbeda dengan atribut tambahan yang ada di class motor. menggunakan super karena menurunkan sifat dari superclass.