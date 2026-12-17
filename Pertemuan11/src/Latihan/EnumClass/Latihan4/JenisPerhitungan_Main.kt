package Latihan.EnumClass.Latihan4
// Calvin Juniando

fun main() {
    println("======================================")
    println("      APLIKASI ENUM CLASS KOTLIN")
    println(" LUAS DAN KELILING PERSEGI PANJANG")
    println("======================================")

    // INPUT PANJANG DAN LEBAR
    print("Masukkan Panjang : ")
    val panjang = readln().toDoubleOrNull() ?: 0.0

    print("Masukkan Lebar   : ")
    val lebar = readln().toDoubleOrNull() ?: 0.0

    // MEMBUAT OBJECT PERSEGI PANJANG
    val persegi = PersegiPanjang(panjang, lebar)

    // MEMILIH PERHITUNGAN MENGGUNAKAN ENUM
    println("\nPilih Perhitungan:")
    println("1. Luas")
    println("2. Keliling")
    println("3. Luas dan Keliling")
    print("Masukkan Pilihan (1-3): ")
    val pilihan = readln()

    val jenis = when (pilihan) {
        "1" -> JenisPerhitungan.Luas
        "2" -> JenisPerhitungan.Keliling
        "3" -> JenisPerhitungan.Semua
        else -> null
    }

    // MENAMPILKAN HASIL
    println("\n======================================")
    println("          HASIL PERHITUNGAN")
    println("======================================")

    println("Panjang Persegi Panjang  : ${persegi.panjang} cm")
    println("Lebar Persegi Panjang    : ${persegi.lebar} cm")

    when (jenis) {
        JenisPerhitungan.Luas -> {
            println("Luas     : ${persegi.hitungLuas()} cm2")
        }
        JenisPerhitungan.Keliling -> {
            println("Keliling : ${persegi.hitungKeliling()} cm")
        }
        JenisPerhitungan.Semua -> {
            println("Luas     : ${persegi.hitungLuas()} cm2")
            println("Keliling : ${persegi.hitungKeliling()} cm")
        }
        null -> {
            println("Pilihan tidak valid!")
        }
    }

    println("======================================")
}
