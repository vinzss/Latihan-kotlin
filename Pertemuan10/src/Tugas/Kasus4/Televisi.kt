package Tugas.Kasus4
// Calvin Juniando

class Televisi(
    merek: String,
    harga: Double,
    val ukuranLayar: Int
) : Elektronik(merek, harga) {

    override fun tampilkanData() {
        println("\n===== DATA TELEVISI =====")
        super.tampilkanData()
        println("Ukuran Layar : $ukuranLayar Inch")
    }
}
