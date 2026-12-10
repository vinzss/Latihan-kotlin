package Latihan.Interface.Latihan3
// Calvin Juniando

// Class Motor mengimplementasikan interface menggunakan tanda :
class Motor : Kendaraan {
    // Setiap class memiliki implementasi method yang berbeda
    override fun hidupkan() {
        println("Motor dinyalakan dengan Starter")
    }

    override fun matikan() {
        println("Motor dimatikan")
    }
}
