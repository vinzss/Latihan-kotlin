package Tugas.Kasus4
// Calvin Juniando

fun main() {
    println("=========================================")
    println("      APLIKASI BANGUN RUANG KOTLIN")
    println("=========================================")
    println("1. Kubus")
    println("2. Balok")
    println("3. Tabung")
    println("4. Bola")
    print("Pilih Bangun Ruang (1-4): ")
    val pilihan = readln().toIntOrNull()

    val bangunRuang = when (pilihan) {
        1 -> BangunRuang.KUBUS
        2 -> BangunRuang.BALOK
        3 -> BangunRuang.TABUNG
        4 -> BangunRuang.BOLA
        else -> null
    }

    if (bangunRuang == null) {
        println("Pilihan bangun ruang tidak valid!")
        return
    }

    var volume = 0.0
    var luasPermukaan = 0.0

    when (bangunRuang) {
        BangunRuang.KUBUS -> {
            print("Masukkan Sisi        : ")
            val s = readln().toDoubleOrNull() ?: 0.0
            volume = s * s * s
            luasPermukaan = 6 * s * s
        }
        BangunRuang.BALOK -> {
            print("Masukkan Panjang     : ")
            val p = readln().toDoubleOrNull() ?: 0.0
            print("Masukkan Lebar       : ")
            val l = readln().toDoubleOrNull() ?: 0.0
            print("Masukkan Tinggi      : ")
            val t = readln().toDoubleOrNull() ?: 0.0
            volume = p * l * t
            luasPermukaan = 2 * (p * l + p * t + l * t)
        }
        BangunRuang.TABUNG -> {
            print("Masukkan Jari-jari   : ")
            val r = readln().toDoubleOrNull() ?: 0.0
            print("Masukkan Tinggi      : ")
            val t = readln().toDoubleOrNull() ?: 0.0
            volume = Math.PI * r * r * t
            luasPermukaan = 2 * Math.PI * r * (r + t)
        }
        BangunRuang.BOLA -> {
            print("Masukkan Jari-jari   : ")
            val r = readln().toDoubleOrNull() ?: 0.0
            volume = (4.0 / 3.0) * Math.PI * r * r * r
            luasPermukaan = 4 * Math.PI * r * r
        }
    }

    println("\n=========================================")
    println("HASIL PERHITUNGAN")
    println("=========================================")
    println("Bangun Ruang   : ${bangunRuang.name}")
    println("Volume         : ${String.format("%.2f", volume)}")
    println("Luas Permukaan : ${String.format("%.2f", luasPermukaan)}")
    println("=========================================")
}
