package Latihan.Interface.Latihan3
// Calvin Juniando

// Class Mobil mengimplementasikan interface menggunakan tanda :
class Mobil : Kendaraan {
    // Setiap class memiliki implementasi method yang berbeda
    override fun hidupkan() {
        println("Mobil dinyalakan dengan kunci")
    }

    override fun matikan() {
        println("Mobil dimatikan")
    }
}
