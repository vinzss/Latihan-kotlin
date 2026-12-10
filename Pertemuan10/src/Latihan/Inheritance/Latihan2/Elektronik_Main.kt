package Latihan.Inheritance.Latihan2
// Calvin Juniando

// Program Utama
fun main() {
    println("==================================")
    println("   APLIKASI MANAJEMEN ELEKTRONIK")
    println("==================================")

    // Input data televisi
    println("\nINPUT DATA TELEVISI")

    print("Merek Televisi : ")
    val merekTV = readLine() ?: ""

    print("Harga Televisi : ")
    val hargaTV = readLine()?.toDoubleOrNull() ?: 0.0

    print("Ukuran Layar   : ")
    val ukuran = readLine()?.toIntOrNull() ?: 0

    // Membuat objek televisi
    val tv = Televisi(merekTV, hargaTV, ukuranLayar = ukuran)

    // Input data laptop
    println("\nINPUT DATA LAPTOP")

    print("Merek Laptop : ")
    val merekLaptop = readLine() ?: ""

    print("Harga Laptop : ")
    val hargaLaptop = readLine()?.toDoubleOrNull() ?: 0.0

    print("RAM Laptop   : ")
    val ram = readLine()?.toIntOrNull() ?: 0

    // Membuat objek laptop
    val laptop = Laptop(merekLaptop, hargaLaptop, ram)

    // Menampilkan data
    println("\n==================================")
    println("       DATA ALAT ELEKTRONIK")
    println("==================================")

    tv.tampilkanData()
    laptop.tampilkanData()
}
