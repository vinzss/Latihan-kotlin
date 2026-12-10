package Tugas.Kasus1
// Calvin Juniando

class PersegiPanjang(
    val panjang: Double,
    val lebar: Double
) : BangunDatar() {
    override fun hitungLuas(): Double {
        return panjang * lebar
    }

    override fun hitungKeliling(): Double {
        return 2 * (panjang + lebar)
    }
}
