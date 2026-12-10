package Latihan.Inheritance.Latihan2
// Calvin Juniando

// Class Induk
open class Elektronik(
    val merek: String,
    val harga: Double
) {
    open fun tampilkanData() {
        println("Merek : $merek")
        println("Harga : Rp$harga")
    }
}
