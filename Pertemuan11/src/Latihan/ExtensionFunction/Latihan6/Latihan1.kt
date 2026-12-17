package Latihan.ExtensionFunction.Latihan6
// Calvin Juniando

fun String.jumlahKarakter(): Int {
    // this.length mengambil jumlah karakter dari String yang memanggil fungsi tersebut
    return this.length
}

fun main() {
    val nama = "Pemrograman Kotlin"

    println("Nama: $nama")
    println("Jumlah Karakter: ${nama.jumlahKarakter()}")
}
