package com.example.lamquen_24150531223046

data class LuotNhan(
    val maLuot_2304: String,
    val hoTen_2304: String,
    val soLuong_2304: Int
)

fun String.chuanHoaTen_2304(): String {
    return this.trim().replace(Regex("\\s+"), " ")
}

object QuyTacPhieu_2304 {
    fun taoMaPhieu_2304(soThuTu: Int): String {
        return "L$soThuTu"
    }
}