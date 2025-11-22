import java.util.Scanner

// Hàm tìm ước chung lớn nhất
fun gcd(a: Int, b: Int): Int {
    return if (b == 0) a else gcd(b, a % b)
}

// Lớp để xử lý phân số
class PhanSo(var tuSo: Int, var mauSo: Int) {

    // Nhập tử và mẫu, không cho nhập số 0
    fun nhap() {
        val scanner = Scanner(System.`in`)
        do {
            print("  Nhập tử số: ")
            tuSo = scanner.nextInt()
            if (tuSo == 0) println("Tử số phải khác 0. Vui lòng nhập lại.")
        } while (tuSo == 0)

        do {
            print("  Nhập mẫu số: ")
            mauSo = scanner.nextInt()
            if (mauSo == 0) println("Mẫu số phải khác 0. Vui lòng nhập lại.")
        } while (mauSo == 0)
    }

    // Định dạng in ra màn hình là a/b
    override fun toString(): String {
        return "$tuSo/$mauSo"
    }

    // Rút gọn phân số
    fun toiGian() {
        val ucln = gcd(Math.abs(tuSo), Math.abs(mauSo))
        tuSo /= ucln
        mauSo /= ucln
        // Đảm bảo mẫu luôn dương cho thống nhất
        if (mauSo < 0) {
            tuSo = -tuSo
            mauSo = -mauSo
        }
    }

    // So sánh phân số hiện tại với phân số khác (ps2)
    // Trả về -1 (nhỏ hơn), 0 (bằng), 1 (lớn hơn)
    fun soSanh(ps2: PhanSo): Int {
        val giaTri1 = this.tuSo.toLong() * ps2.mauSo
        val giaTri2 = ps2.tuSo.toLong() * this.mauSo
        return when {
            giaTri1 < giaTri2 -> -1
            giaTri1 > giaTri2 -> 1
            else -> 0
        }
    }

    // Cộng phân số hiện tại với ps2
    fun tinhTong(ps2: PhanSo): PhanSo {
        val tongTuSo = this.tuSo * ps2.mauSo + ps2.tuSo * this.mauSo
        val tongMauSo = this.mauSo * ps2.mauSo
        val ketQua = PhanSo(tongTuSo, tongMauSo)
        ketQua.toiGian() // Trả về kết quả đã được rút gọn
        return ketQua
    }
}

fun main() {
    val scanner = Scanner(System.`in`)

    // 1. Nhập mảng phân số
    print("Nhập số lượng phân số: ")
    val n = scanner.nextInt()
    val mangPhanSo = Array(n) { PhanSo(1, 1) }

    println("\n--- NHẬP MẢNG PHÂN SỐ ---")
    for (i in mangPhanSo.indices) {
        println("Nhập phân số thứ ${i + 1}:")
        mangPhanSo[i].nhap()
    }

    // 2. In mảng vừa nhập
    println("\n--- MẢNG PHÂN SỐ VỪA NHẬP ---")
    println(mangPhanSo.joinToString("  "))

    // 3. Tối giản các phân số
    println("\n--- MẢNG SAU KHI TỐI GIẢN ---")
    mangPhanSo.forEach { it.toiGian() }
    println(mangPhanSo.joinToString("  "))

    // 4. Tính tổng
    println("\n--- TỔNG CÁC PHÂN SỐ ---")
    var tong = PhanSo(0, 1) // Bắt đầu tổng bằng 0
    for (ps in mangPhanSo) {
        tong = tong.tinhTong(ps)
    }
    println("Tổng các phân số là: $tong")

    // 5. Tìm max
    println("\n--- PHÂN SỐ LỚN NHẤT ---")
    var maxPhanSo = mangPhanSo[0]
    for (i in 1 until mangPhanSo.size) {
        if (mangPhanSo[i].soSanh(maxPhanSo) > 0) {
            maxPhanSo = mangPhanSo[i]
        }
    }
    println("Phân số lớn nhất trong mảng là: $maxPhanSo")

    // 6. Sắp xếp giảm dần
    println("\n--- MẢNG SAU KHI SẮP XẾP GIẢM DẦN ---")
    mangPhanSo.sortWith(Comparator { ps1, ps2 -> ps2.soSanh(ps1) }) // Dùng soSanh để sắp xếp
    println(mangPhanSo.joinToString("  "))
}