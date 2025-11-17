package com.ptit.entity;

import javax.persistence.*;


// khach hang
@Entity
@Table(name = "khach_hang")
public class KhachHangEntity {

    @Id
    @Column(name = "ma_kh")
    private String maKh;

    @Column(name = "diem_tich_luy")
    private int diemTichLuy;

    @OneToOne
    @JoinColumn(name = "ma_kh")
    private TaiKhoanEntity taiKhoan;

    public String getMaKh() {
        return maKh;
    }

    public void setMaKh(String maKh) {
        this.maKh = maKh;
    }

    public int getDiemTichLuy() {
        return diemTichLuy;
    }

    public void setDiemTichLuy(int diemTichLuy) {
        this.diemTichLuy = diemTichLuy;
    }

    public TaiKhoanEntity getTaiKhoan() {
        return taiKhoan;
    }

    public void setTaiKhoan(TaiKhoanEntity taiKhoan) {
        this.taiKhoan = taiKhoan;
    }
}
