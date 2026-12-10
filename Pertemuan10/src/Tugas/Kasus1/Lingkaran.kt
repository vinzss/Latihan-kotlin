package Tugas.Kasus1
// Calvin Juniando

class Lingkaran(val jariJari: Double) : BangunDatar() {
    override fun hitungLuas(): Double {
        return Math.PI * jariJari * jariJari
    }

    override fun hitungKeliling(): Double {
        return 2 * Math.PI * jariJari
    }
}
