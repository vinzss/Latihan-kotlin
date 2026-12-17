package Tugas.Kasus2
// Calvin Juniando

fun main() {
    println("=============================================")
    println("        APLIKASI PENJUALAN KENDARAAN")
    println("=============================================")

    print("Masukkan Nama Pembeli    : ")
    val namaPembeli = readln()

    print("Masukkan Nama Kendaraan  : ")
    val namaKendaraan = readln()

    print("Masukkan Merek Kendaraan : ")
    val merek = readln()

    print("Masukkan Jenis Kendaraan : ")
    val jenis = readln()

    print("Masukkan Harga Kendaraan : Rp ")
    val harga = readln().toDoubleOrNull() ?: 0.0

    print("Masukkan Jumlah Beli     : ")
    val jumlahBeli = readln().toIntOrNull() ?: 0

    val penjualan = Penjualan(
        namaPembeli = namaPembeli,
        namaKendaraan = namaKendaraan,
        merek = merek,
        jenis = jenis,
        hargaSatuan = harga,
        jumlahBeli = jumlahBeli
    )

    println("\n=============================================")
    println("               STRUK PENJUALAN")
    println("=============================================")
    println("Nama Pembeli   : ${penjualan.namaPembeli}")
    println("Nama Kendaraan : ${penjualan.namaKendaraan}")
    println("Merek          : ${penjualan.merek}")
    println("Jenis          : ${penjualan.jenis}")
    println("Harga Satuan   : Rp ${penjualan.hargaSatuan}")
    println("Jumlah Beli    : ${penjualan.jumlahBeli}")
    println("---------------------------------------------")
    println("Total Harga    : Rp ${penjualan.totalPenjualan()}")
    println("=============================================")
    println("        TERIMA KASIH ATAS PEMBELIAN")
    println("=============================================")
}
