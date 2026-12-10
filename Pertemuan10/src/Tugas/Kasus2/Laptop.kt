package Tugas.Kasus2
// Calvin Juniando

class Laptop(
    val merek: String,
    val harga: Double,
    val ram: Int
) : Elektronik {

    override fun tampilkanData() {
        println("\n===== DATA LAPTOP =====")
        println("Merek : $merek")
        println("Harga : Rp$harga")
        println("RAM   : $ram GB")
    }

    override fun hidupkan() {
        println("Laptop dinyalakan menggunakan tombol power")
    }

    override fun matikan() {
        println("Laptop dimatikan")
    }
}
