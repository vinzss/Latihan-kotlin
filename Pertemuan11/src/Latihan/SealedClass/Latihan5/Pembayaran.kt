package Latihan.SealedClass.Latihan5
// Calvin Juniando

sealed class Pembayaran

object Menunggu : Pembayaran()

fun tampilkanStatus(status: Pembayaran) {
    when (status) {
        is Berhasil -> {
            println("Pembayaran: ${status.pesan}")
        }
        is Gagal -> {
            println("Pembayaran: ${status.pesan}")
        }
        Menunggu -> {
            println("Pembayaran sedang diproses")
        }
    }
}
