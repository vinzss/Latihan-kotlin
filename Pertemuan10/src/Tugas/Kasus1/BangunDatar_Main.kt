package Tugas.Kasus1
// Calvin Juniando

fun main() {
    while (true) {
        println("======================================")
        println("        APLIKASI BANGUN DATAR")
        println("======================================")
        println("1. Persegi")
        println("2. Persegi Panjang")
        println("3. Segitiga")
        println("4. Lingkaran")
        println("0. Keluar")
        println("======================================")
        print("Pilih Bangun Datar: ")
        val pilihan = readLine()?.toIntOrNull()

        val bangunDatar: BangunDatar? = when (pilihan) {
            1 -> {
                print("Masukkan sisi: ")
                val sisi = readLine()?.toDoubleOrNull() ?: 0.0
                Persegi(sisi)
            }
            2 -> {
                print("Masukkan panjang: ")
                val panjang = readLine()?.toDoubleOrNull() ?: 0.0
                print("Masukkan lebar: ")
                val lebar = readLine()?.toDoubleOrNull() ?: 0.0
                PersegiPanjang(panjang, lebar)
            }
            3 -> {
                print("Masukkan alas: ")
                val alas = readLine()?.toDoubleOrNull() ?: 0.0
                print("Masukkan tinggi: ")
                val tinggi = readLine()?.toDoubleOrNull() ?: 0.0
                print("Masukkan sisi A: ")
                val sisiA = readLine()?.toDoubleOrNull() ?: 0.0
                print("Masukkan sisi B: ")
                val sisiB = readLine()?.toDoubleOrNull() ?: 0.0
                print("Masukkan sisi C: ")
                val sisiC = readLine()?.toDoubleOrNull() ?: 0.0
                Segitiga(alas, tinggi, sisiA, sisiB, sisiC)
            }
            4 -> {
                print("Masukkan jari-jari: ")
                val r = readLine()?.toDoubleOrNull() ?: 0.0
                Lingkaran(r)
            }
            0 -> {
                println("Terima kasih telah menggunakan aplikasi ini.")
                break
            }
            else -> {
                println("Pilihan tidak valid!\n")
                null
            }
        }

        if (bangunDatar != null) {
            println("\n===== HASIL PERHITUNGAN =====")
            println("Luas     : ${String.format("%.2f", bangunDatar.hitungLuas())}")
            println("Keliling : ${String.format("%.2f", bangunDatar.hitungKeliling())}")
            println()
        }
    }
}
