package Tugas

fun main() {
    println("KALKULATOR LAMBDA KOTLIN")
    print("Masukkan Angka Pertama : ")
    val angka1 = readln().toDoubleOrNull()
    print("Masukkan Angka Kedua   : ")
    val angka2 = readln().toDoubleOrNull()

//    cek angka ga boleh 0
    if (angka1 == null || angka2 == null || angka1 <= 0 || angka2 <= 0) {
        println("Nilai harus berupa angka dan lebih besar dari Nol!")
        return
    }

    println("Pilih Operasi:")
    println("1. Penjumlahan")
    println("2. Pengurangan")
    println("3. Perkalian")
    println("4. Pembagian")
    print("Pilihan Anda: ")
    val pilihan = readln().toIntOrNull()

//    fungsi lamba
    val tambah = { a: Double, b: Double -> a + b }
    val kurang = { a: Double, b: Double -> a - b }
    val kali = { a: Double, b: Double -> a * b }
    val bagi = { a: Double, b: Double -> a / b }

    // Pilihan lanjutan
    val hasil = when (pilihan) {
        1 -> tambah(angka1, angka2)
        2 -> kurang(angka1, angka2)
        3 -> kali(angka1, angka2)
        4 -> bagi(angka1, angka2)
        else -> {
            println("Pilihan operasi tidak valid!")
            return
        }
    }

    println("Hasil: $hasil")
}