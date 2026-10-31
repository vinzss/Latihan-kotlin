package Latihan
//calvin juniando
fun main() {
    val tambah = { a: Double, b: Double -> a + b }
    val kurang = { a: Double, b: Double -> a - b }
    val kali = { a: Double, b: Double -> a * b }
    val bagi = { a: Double, b: Double -> a / b }

    println("Tambah: ${tambah(10.0, 5.0)}")
    println("Kurang: ${kurang(10.0, 5.0)}")
    println("Kali: ${kali(10.0, 5.0)}")
    println("Bagi: ${bagi(10.0, 5.0)}")
}