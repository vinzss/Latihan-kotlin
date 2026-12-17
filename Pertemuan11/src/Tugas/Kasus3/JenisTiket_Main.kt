package Tugas.Kasus3
// Calvin Juniando

fun main() {
    println("=== APLIKASI PEMESANAN TIKET BIOSKOP ===")
    println("1. REGULER")
    println("2. VIP")
    println("3. VVIP")
    print("Pilih jenis tiket (1-3): ")
    val pilihan = readln().toIntOrNull()

    val jenisTiket = when (pilihan) {
        1 -> JenisTiket.REGULER
        2 -> JenisTiket.VIP
        3 -> JenisTiket.VVIP
        else -> null
    }

    if (jenisTiket == null) {
        println("Pilihan tiket tidak valid!")
        return
    }

    print("Masukkan jumlah tiket: ")
    val jumlah = readln().toIntOrNull() ?: 0
    val totalBayar = jenisTiket.harga * jumlah

    println("\n=== DETAIL PEMESANAN ===")
    println("Jenis Tiket : ${jenisTiket.name}")
    println("Harga Tiket : Rp ${jenisTiket.harga}")
    println("Jumlah      : $jumlah")
    println("Total Bayar : Rp $totalBayar")
}
