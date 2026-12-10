package Tugas.Kasus2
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
    val tv = Televisi(merekTV, hargaTV, ukuranLayar)

    // Input data laptop
    println("\nINPUT DATA LAPTOP")
    print("Merek : ")
    val merekLaptop = readLine() ?: ""
    print("Harga : ")
    val hargaLaptop = readLine()?.toDoubleOrNull() ?: 0.0
    print("RAM : ")
    val ram = readLine()?.toIntOrNull() ?: 0
    val laptop = Laptop(merekLaptop, hargaLaptop, ram)

    // Input data smartphone
    println("\nINPUT DATA SMARTPHONE")
    print("Merek : ")
    val merekHP = readLine() ?: ""
    print("Harga : ")
    val hargaHP = readLine()?.toDoubleOrNull() ?: 0.0
    print("Memori : ")
    val memori = readLine()?.toIntOrNull() ?: 0
    val smartphone = Smartphone(merekHP, hargaHP, memori)

    // Menampilkan data
    println("\n==================================")
    println("        DATA ALAT ELEKTRONIK")
    println("==================================")

    val daftarElektronik: List<Elektronik> = listOf(tv, laptop, smartphone)
    for (alat in daftarElektronik) {
        alat.tampilkanData()
        alat.hidupkan()
        alat.matikan()
    }
}
