package Tugas.Kasus1
// Calvin Juniando

class Persegi(val sisi: Double) : BangunDatar() {
    override fun hitungLuas(): Double {
        return sisi * sisi
    }

    override fun hitungKeliling(): Double {
        return 4 * sisi
    }
}
