package Tugas.Kasus2
// Calvin Juniando

class Televisi(
    val merek: String,
    val harga: Double,
    val ukuranLayar: Int
) : Elektronik {

    override fun tampilkanData() {
        println("\n===== DATA TELEVISI =====")
        println("Merek        : $merek")
        println("Harga        : Rp$harga")
        println("Ukuran Layar : $ukuranLayar Inch")
    }

    override fun hidupkan() {
        println("Televisi dinyalakan menggunakan remote")
    }

    override fun matikan() {
        println("Televisi dimatikan")
    }
}
