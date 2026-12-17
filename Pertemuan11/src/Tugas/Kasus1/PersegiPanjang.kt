package Tugas.Kasus1
// Calvin Juniando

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
