package Latihan.Inheritance.Latihan2
// Calvin Juniando

// Class Anak Televisi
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
