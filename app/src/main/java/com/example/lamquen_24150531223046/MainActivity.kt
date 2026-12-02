package com.example.lamquen_24150531223046

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    var luotCuoi_2304: LuotNhan? = null
    private var boDem_2304 = 0

    private lateinit var txtSinhVien: TextView
    private lateinit var edtTen: EditText
    private lateinit var edtSoLuong: EditText
    private lateinit var btnKiemTra: Button
    private lateinit var btnXoa: Button
    private lateinit var txtKetQua: TextView
    private lateinit var txtMaLuot: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        anhXaView_2304()
        txtSinhVien.text = "Trương Văn Cường - 2415053122304 - TRY20"

        btnKiemTra.setOnClickListener {
            kiemTra_2304()
        }

        btnXoa.setOnClickListener {
            xoa_2304()
        }
    }

    private fun anhXaView_2304() {
        txtSinhVien = findViewById(R.id.txtSinhVien)
        edtTen = findViewById(R.id.edtTen)
        edtSoLuong = findViewById(R.id.edtSoLuong)
        btnKiemTra = findViewById(R.id.btnKiemTra)
        btnXoa = findViewById(R.id.btnXoa)
        txtKetQua = findViewById(R.id.txtKetQua)
        txtMaLuot = findViewById(R.id.txtMaLuot)
    }

    fun kiemTra_2304() {
        val tenChuan = edtTen.text.toString().chuanHoaTen_2304()
        val soLuongNhap = edtSoLuong.text.toString().trim()
        val soLuong = soLuongNhap.toIntOrNull()

        val tenHopLe = tenChuan.length in 2..40
        val soLuongHopLe = soLuong != null && soLuong in 1..9

        if (!tenHopLe || !soLuongHopLe) {
            luotCuoi_2304 = null
            txtKetQua.text = "Lỗi: Tên dài 2-40 ký tự, số lượng là số nguyên 1-9."
            txtMaLuot.text = ""
            return
        }

        boDem_2304 += 1
        val maMoi = QuyTacPhieu_2304.taoMaPhieu_2304(boDem_2304)

        luotCuoi_2304 = LuotNhan(
            maLuot_2304 = maMoi,
            hoTen_2304 = tenChuan,
            soLuong_2304 = soLuong!!
        )

        hienThiLuotCuoi_2304()
    }

    private fun hienThiLuotCuoi_2304() {
        val luot = luotCuoi_2304
        if (luot != null) {
            txtKetQua.text = "Xin chào ${luot.hoTen_2304}, số lượng: ${luot.soLuong_2304}"
            txtMaLuot.text = luot.maLuot_2304
        } else {
            txtKetQua.text = ""
            txtMaLuot.text = ""
        }
    }

    fun xoa_2304() {
        luotCuoi_2304 = null
        edtTen.text.clear()
        edtSoLuong.text.clear()
        txtKetQua.text = ""
        txtMaLuot.text = ""
    }
}