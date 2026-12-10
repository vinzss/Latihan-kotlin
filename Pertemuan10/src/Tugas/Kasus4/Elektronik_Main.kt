package Tugas.Kasus4
// Calvin Juniando

fun main() {
    println("==================================")
    println("      MANAJEMEN ALAT ELEKTRONIK")
    println("==================================")

    // Input data televisi
    println("\nINPUT DATA TELEVISI")
    print("Merek : ")
    val merekTV = readLine() ?: ""
    print("Harga : ")
    val hargaTV = readLine()?.toDoubleOrNull() ?: 0.0
    print("Ukuran Layar : ")
    val ukuranLayar = readLine()?.toIntOrNull() ?: 0

    // Input data laptop
    println("\nINPUT DATA LAPTOP")
    print("Merek : ")
    val merekLaptop = readLine() ?: ""
    print("Harga : ")
    val hargaLaptop = readLine()?.toDoubleOrNull() ?: 0.0
    print("RAM : ")
    val ram = readLine()?.toIntOrNull() ?: 0

    // Input data smartphone
    println("\nINPUT DATA SMARTPHONE")
    print("Merek : ")
    val merekHP = readLine() ?: ""
    print("Harga : ")
    val hargaHP = readLine()?.toDoubleOrNull() ?: 0.0
    print("Memori : ")
    val memori = readLine()?.toIntOrNull() ?: 0

    // Polymorphism: menyimpan berbagai objek turunan dalam satu List<Elektronik>
    val daftarElektronik: List<Elektronik> = listOf(
        Televisi(merekTV, hargaTV, ukuranLayar),
        Laptop(merekLaptop, hargaLaptop, ram),
        Smartphone(merekHP, hargaHP, memori)
    )

    // Menampilkan data
    println("\n==================================")
    println("        DATA ALAT ELEKTRONIK")
    println("==================================")

    for (elektronik in daftarElektronik) {
        elektronik.tampilkanData()
    }
}
