package Tugas.Kasus4
// Calvin Juniando

class Laptop(
    merek: String,
    harga: Double,
    val ram: Int
) : Elektronik(merek, harga) {

    override fun tampilkanData() {
        println("\n===== DATA LAPTOP =====")
        super.tampilkanData()
        println("RAM : $ram GB")
    }
}
