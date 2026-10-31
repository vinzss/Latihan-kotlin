package Latihan
//calvin juniando
fun main() {
    val buah = mutableListOf("Apel", "Jeruk", "Mangga")

    println("Data Awal        : $buah")

    buah.add("Pisang")
    println("Setelah ditambah : $buah")

    buah[0] = "Anggur"
    println("Setelah diubah   : $buah")

    buah.remove(element = "Jeruk")
    println("Setelah dihapus  : $buah")
}