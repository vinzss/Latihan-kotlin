package Tugas.Kasus4
// Calvin Juniando

open class Elektronik(
    val merek: String,
    val harga: Double
) {
    open fun tampilkanData() {
        println("Merek : $merek")
        println("Harga : Rp$harga")
    }
}
