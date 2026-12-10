package Tugas.Kasus4
// Calvin Juniando

class Smartphone(
    merek: String,
    harga: Double,
    val memori: Int
) : Elektronik(merek, harga) {

    override fun tampilkanData() {
        println("\n===== DATA SMARTPHONE =====")
        super.tampilkanData()
        println("Memori : $memori GB")
    }
}
