package Tugas.Kasus2
// Calvin Juniando

class Smartphone(
    val merek: String,
    val harga: Double,
    val memori: Int
) : Elektronik {

    override fun tampilkanData() {
        println("\n===== DATA SMARTPHONE =====")
        println("Merek  : $merek")
        println("Harga  : Rp$harga")
        println("Memori : $memori GB")
    }

    override fun hidupkan() {
        println("Smartphone dinyalakan menggunakan tombol power")
    }

    override fun matikan() {
        println("Smartphone dimatikan")
    }
}
