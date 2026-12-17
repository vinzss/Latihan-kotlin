package Latihan.EnumClass.Latihan4
// Calvin Juniando

// ENUM Class
enum class JenisPerhitungan {
    Luas,
    Keliling,
    Semua
}

// CLASS PERSEGI PANJANG
data class PersegiPanjang(
    val panjang: Double,
    val lebar: Double
) {
    fun hitungLuas(): Double {
        return panjang * lebar
    }

    fun hitungKeliling(): Double {
        return 2 * (panjang + lebar)
    }
}
