package Tugas.Kasus1
// Calvin Juniando

fun main() {
    println("======================================")
    println("  APLIKASI DATA CLASS DENGAN KOTLIN")
    println("  LUAS DAN KELILING PERSEGI PANJANG")
    println("======================================")

    print("Masukkan Panjang : ")
    val panjang = readln().toDoubleOrNull() ?: 0.0

    print("Masukkan Lebar   : ")
    val lebar = readln().toDoubleOrNull() ?: 0.0

    val persegiPanjang = PersegiPanjang(panjang, lebar)

    println("\n======================================")
    println("          HASIL PERHITUNGAN")
    println("======================================")
    println("Panjang Persegi Panjang  : ${persegiPanjang.panjang} cm")
    println("Lebar Persegi Panjang    : ${persegiPanjang.lebar} cm")
    println("--------------------------------------")
    println("Luas Persegi Panjang     : ${persegiPanjang.hitungLuas()} cm2")
    println("Keliling Persegi Panjang : ${persegiPanjang.hitungKeliling()} cm")
    println("======================================")
}
