package Latihan
//calvin juniando
fun main() {
    println("========== APLIKASI KASIR MINIMARKET ==========")
    print("Nama Pelanggan : ")
    val nama = readln().trim()

    if (nama.isBlank()) {
        println("Nama Pelanggan tidak boleh kosong!")
        return
    }

    print("Nama Barang : ")
    val barang = readln().trim()
    if (barang.isBlank()) {
        println("Nama Barang tidak boleh kosong!")
        return
    }

    print("Harga Barang (Rp) : ")
    val harga = readln().toLongOrNull()
    print("Jumlah Barang : ")
    val jumlah = readln().toIntOrNull()

    if (harga == null || jumlah == null || harga <= 0 || jumlah <= 0) {
        println("Harga dan jumlah harus berupa angka positif!")
        return
    }

    // Lambda menghitung subtotal
    val hitungSubtotal: (Long, Int) -> Long = { h, j -> h * j }

    // Lambda menentukan persentase diskon
    val hitungDiskon: (Long) -> Double = { subtotal ->
        when {
            subtotal >= 500_000 -> 0.10
            subtotal >= 250_000 -> 0.05
            else -> 0.0
        }
    }

    // Lambda menghitung nominal diskon
    val nominalDiskon: (Long, Double) -> Long = { subtotal, persen ->
        (subtotal * persen).toLong()
    }

    // Lambda menghitung total pembayaran
    val hitungTotal: (Long, Long) -> Long = { subtotal, diskon -> subtotal - diskon }

    val subtotal = hitungSubtotal(harga, jumlah)
    val persen = hitungDiskon(subtotal)
    val diskon = nominalDiskon(subtotal, persen)
    val total = hitungTotal(subtotal, diskon)

    print("\nMasukkan Uang Pembayaran (Rp): ")
    val bayar = readln().toLongOrNull()

    if (bayar == null || bayar < total) {
        println("Pembayaran tidak valid atau uang kurang!")
        return
    }

    val kembalian = bayar - total

    // Cetak struk
    println("\n================ STRUK BELANJA ================")
    println("Pelanggan    : $nama")
    println("Barang       : $barang")
    println("Harga        : Rp$harga")
    println("Jumlah       : $jumlah")
    println("----------------------------------------------")
    println("Subtotal     : Rp$subtotal")
    println("Diskon       : Rp$diskon")
    println("Total        : Rp$total")
    println("Pembayaran   : Rp$bayar")
    println("Kembalian    : Rp$kembalian")
    println("==============================================")
    println("Terima kasih telah berbelanja!")
}