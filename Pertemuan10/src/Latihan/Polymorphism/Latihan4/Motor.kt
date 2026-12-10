package Latihan.Polymorphism.Latihan4
// Calvin Juniando

// turunan dari Kendaraan menggunakan tanda : Kendaraan()
class Motor : Kendaraan() {
    // override digunakan untuk mengubah implementasi method dari class induk
    override fun tampilkanInfo() {
        println("Jenis Kendaraan : Motor")
        println("Merek           : Honda")
        println("Jenis Motor     : Matic")
        println()
    }
}
