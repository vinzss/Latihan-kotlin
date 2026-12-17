package Latihan.EnumClass.Latihan3
// Calvin Juniando

fun main() {
    println("=== STATUS MAHASISWA ===")
    println("1. Aktif")
    println("2. Cuti")
    println("3. Lulus")
    print("Pilih Status: ")

    val pilihan = readln().toIntOrNull()

    val status = when (pilihan) {
        1 -> Status.Aktif
        2 -> Status.Cuti
        3 -> Status.Lulus
        else -> null
    }

    if (status != null) {
        println("Status: $status")
    } else {
        println("Pilihan Tidak Tersedia")
    }
}
