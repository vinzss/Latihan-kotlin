package Latihan.DataClass.Latihan1
// Calvin Juniando

fun main() {
    val mhs1 = Mahasiswa(
        nim = "2022048765",
        nama = "Andi Sanjaya",
        jurusan = "Teknik Informatika"
    )

    // Fungsi copy() membuat objek baru berdasarkan objek sebelumnya,
    // tetapi nama diubah menjadi Budi. Objek mhs1 tetap tidak berubah.
    val mhs2 = mhs1.copy(
        nama = "Budi"
    )

    println("=== DATA MAHASISWA ===")
    println(mhs1)

    println("\n=== DATA MAHASISWA COPY ===")
    println(mhs2)
}
