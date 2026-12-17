package Latihan.SealedClass.Latihan5
// Calvin Juniando

fun main() {
    val status1 = Berhasil(pesan = "Transaksi berhasil")
    val status2 = Gagal(pesan = "Saldo tidak cukup")
    val status3 = Menunggu

    tampilkanStatus(status1)
    tampilkanStatus(status2)
    tampilkanStatus(status3)
}
