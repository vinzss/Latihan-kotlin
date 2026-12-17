package Tugas.Kasus2
// Calvin Juniando

data class Penjualan(
    val namaPembeli: String,
    val namaKendaraan: String,
    val merek: String,
    val jenis: String,
    val hargaSatuan: Double,
    val jumlahBeli: Int
) {
    fun totalPenjualan(): Double {
        return hargaSatuan * jumlahBeli
    }
}
