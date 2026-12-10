package Tugas.Kasus1
// Calvin Juniando

class Segitiga(
    val alas: Double,
    val tinggi: Double,
    val sisiA: Double,
    val sisiB: Double,
    val sisiC: Double
) : BangunDatar() {
    override fun hitungLuas(): Double {
        return 0.5 * alas * tinggi
    }

    override fun hitungKeliling(): Double {
        return sisiA + sisiB + sisiC
    }
}
