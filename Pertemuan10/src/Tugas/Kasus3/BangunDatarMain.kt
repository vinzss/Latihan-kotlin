package Tugas.Kasus3
// Calvin Juniando

fun main() {
    println("=== APLIKASI BANGUN DATAR ===")
    println("1. Persegi")
    println("2. Persegi Panjang")
    println("3. Lingkaran")
    println("4. Segitiga")
    print("Pilih bangun datar: ")
    val pilihan = readLine()?.toIntOrNull()

    val bangunDatar: BangunDatar? = when (pilihan) {
        1 -> {
            print("Masukkan Sisi    : ")
            val sisi = readLine()?.toDoubleOrNull() ?: 0.0
            Persegi(sisi)
        }
        2 -> {
            print("Masukkan Panjang : ")
            val panjang = readLine()?.toDoubleOrNull() ?: 0.0
            print("Masukkan Lebar   : ")
            val lebar = readLine()?.toDoubleOrNull() ?: 0.0
            PersegiPanjang(panjang, lebar)
        }
        3 -> {
            print("Masukkan Jari-jari : ")
            val r = readLine()?.toDoubleOrNull() ?: 0.0
            Lingkaran(r)
        }
        4 -> {
            print("Masukkan Alas   : ")
            val alas = readLine()?.toDoubleOrNull() ?: 0.0
            print("Masukkan Tinggi : ")
            val tinggi = readLine()?.toDoubleOrNull() ?: 0.0
            print("Masukkan Sisi A : ")
            val sisiA = readLine()?.toDoubleOrNull() ?: 0.0
            print("Masukkan Sisi B : ")
            val sisiB = readLine()?.toDoubleOrNull() ?: 0.0
            print("Masukkan Sisi C : ")
            val sisiC = readLine()?.toDoubleOrNull() ?: 0.0
            SegiTiga(alas, tinggi, sisiA, sisiB, sisiC)
        }
        else -> {
            println("Pilihan tidak valid!")
            null
        }
    }

    if (bangunDatar != null) {
        println("\n=== HASIL PERHITUNGAN ===")
        println("Luas     : ${bangunDatar.hitungLuas()}")
        println("Keliling : ${bangunDatar.hitungKeliling()}")
    }
}
