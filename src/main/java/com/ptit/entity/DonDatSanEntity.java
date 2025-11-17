package com.ptit.entity;

import javax.persistence.*;
import java.sql.Time;
import java.sql.Timestamp;

@Entity
@Table(name = "don_dat_san")
public class DonDatSanEntity {

    @Id
    @Column(name = "ma_don_dat")
    private String maDonDat;

    @Column(name = "ngay_dat")
    private Timestamp ngayDat;

    @Column(name = "trang_thai_dat")
    private String trangThaiDat;

    @Column(name = "gio_bat_dau")
    private Time gioBatDau;

    @Column(name = "gio_ket_thuc")
    private Time gioKetThuc;

    @ManyToOne
    @JoinColumn(name = "ma_san")
    private SanEntity san;

    @ManyToOne
    @JoinColumn(name = "ma_kh")
    private KhachHangEntity khachHang;

    @Column(name = "tien_coc")
    private Double tienCoc;

    @Column(name = "tong_tien")
    private Double tongTien;

    @ManyToOne
    @JoinColumn(name = "ma_ql_xac_nhan")
    private QuanLyEntity quanLyXacNhan;

    @ManyToOne
    @JoinColumn(name = "ma_km")
    private KhuyenMaiEntity khuyenMai;

    @OneToOne(mappedBy = "donDatSan")
    private HoaDonEntity hoaDon;

    public String getMaDonDat() {
        return maDonDat;
    }

    public void setMaDonDat(String maDonDat) {
        this.maDonDat = maDonDat;
    }

    public Timestamp getNgayDat() {
        return ngayDat;
    }

    public void setNgayDat(Timestamp ngayDat) {
        this.ngayDat = ngayDat;
    }

    public String getTrangThaiDat() {
        return trangThaiDat;
    }

    public void setTrangThaiDat(String trangThaiDat) {
        this.trangThaiDat = trangThaiDat;
    }

    public Time getGioBatDau() {
        return gioBatDau;
    }

    public void setGioBatDau(Time gioBatDau) {
        this.gioBatDau = gioBatDau;
    }

    public Time getGioKetThuc() {
        return gioKetThuc;
    }

    public void setGioKetThuc(Time gioKetThuc) {
        this.gioKetThuc = gioKetThuc;
    }

    public SanEntity getSan() {
        return san;
    }

    public void setSan(SanEntity san) {
        this.san = san;
    }

    public KhachHangEntity getKhachHang() {
        return khachHang;
    }

    public void setKhachHang(KhachHangEntity khachHang) {
        this.khachHang = khachHang;
    }

    public Double getTienCoc() {
        return tienCoc;
    }

    public void setTienCoc(Double tienCoc) {
        this.tienCoc = tienCoc;
    }

    public Double getTongTien() {
        return tongTien;
    }

    public void setTongTien(Double tongTien) {
        this.tongTien = tongTien;
    }

    public QuanLyEntity getQuanLyXacNhan() {
        return quanLyXacNhan;
    }

    public void setQuanLyXacNhan(QuanLyEntity quanLyXacNhan) {
        this.quanLyXacNhan = quanLyXacNhan;
    }

    public KhuyenMaiEntity getKhuyenMai() {
        return khuyenMai;
    }

    public void setKhuyenMai(KhuyenMaiEntity khuyenMai) {
        this.khuyenMai = khuyenMai;
    }

    public HoaDonEntity getHoaDon() {
        return hoaDon;
    }

    public void setHoaDon(HoaDonEntity hoaDon) {
        this.hoaDon = hoaDon;
    }

    // Constructors, getters, setters
}
