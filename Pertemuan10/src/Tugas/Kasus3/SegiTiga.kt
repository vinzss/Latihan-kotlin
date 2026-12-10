package Tugas.Kasus3
// Calvin Juniando

class SegiTiga(
    val alas: Double,
    val tinggi: Double,
    val sisiA: Double,
    val sisiB: Double,
    val sisiC: Double
) : BangunDatar {
    override fun hitungLuas(): Double {
        return 0.5 * alas * tinggi
    }

    override fun hitungKeliling(): Double {
        return sisiA + sisiB + sisiC
    }
}
