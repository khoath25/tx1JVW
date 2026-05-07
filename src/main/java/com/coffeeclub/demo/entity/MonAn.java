package com.coffeeclub.demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "mon_an")
public class MonAn {

    @Id
    @Column(name = "ma_mon", length = 20)
    private String maMon; // Ví dụ: S001

    @Column(name = "ten_mon", nullable = false)
    private String tenMon; // Ví dụ: Đen đá

    @Column(name = "phan_loai")
    private String phanLoai; // Ví dụ: IT01

    @Column(name = "trang_thai")
    private String trangThai;


    // ==========================================
    // 1. CONSTRUCTORS (Hàm khởi tạo)
    // ==========================================

    // Constructor rỗng (Bắt buộc phải có để Spring Data JPA hoạt động)
    public MonAn() {
    }

    // Constructor đầy đủ tham số (Tùy chọn, dùng khi bạn muốn tạo nhanh object bằng code)
    public MonAn(String maMon, String tenMon, String phanLoai, String trangThai) {
        this.maMon = maMon;
        this.tenMon = tenMon;
        this.phanLoai = phanLoai;
        this.trangThai = trangThai;
    }

    // ==========================================
    // 2. GETTER & SETTER
    // ==========================================

    public String getMaMon() {
        return maMon;
    }

    public void setMaMon(String maMon) {
        this.maMon = maMon;
    }

    public String getTenMon() {
        return tenMon;
    }

    public void setTenMon(String tenMon) {
        this.tenMon = tenMon;
    }

    public String getPhanLoai() {
        return phanLoai;
    }

    public void setPhanLoai(String phanLoai) {
        this.phanLoai = phanLoai;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }
}