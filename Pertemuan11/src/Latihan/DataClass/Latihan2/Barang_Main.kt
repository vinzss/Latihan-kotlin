package Latihan.DataClass.Latihan2
// Calvin Juniando

fun main() {
    print("Masukkan Kode Barang  : ")
    val kode = readln()

    print("Masukkan Nama Barang  : ")
    val nama = readln()

    print("Masukkan Harga Barang : ")
    val harga = readln().toDoubleOrNull() ?: 0.0

    val barang = Barang(kode, nama, harga)

    println("\n=== DATA BARANG ===")
    println("Kode Barang  : ${barang.kode}")
    println("Nama Barang  : ${barang.nama}")
    println("Harga Barang : ${barang.harga}")
}
