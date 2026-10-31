package Latihan
//calvin juniando
fun main() {
    val nilai = listOf(80, 75, 90, 85, 70)

    println("Daftar Nilai    : $nilai")
    println("Nilai Pertama   : ${nilai[0]}")
    println("Jumlah Data     : ${nilai.size}")
    println("Nilai Tertinggi : ${nilai.maxOrNull()}")
    println("Nilai Terendah  : ${nilai.minOrNull()}")
    println("Rata-Rata       : ${nilai.average()}")
}