package com.ptit.entity;

import javax.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "hoa_don")
public class HoaDonEntity {

    @Id
    @Column(name = "ma_hoa_don")
    private String maHoaDon;

    @OneToOne
    @JoinColumn(name = "ma_don_dat", unique = true)
    private DonDatSanEntity donDatSan;

    @Column(name = "gia_goc", nullable = false)
    private Double giaGoc;

    @Column(name = "tien_giam_gia")
    private Double tienGiamGia;

    @Column(name = "tong_tien", nullable = false)
    private Double tongTien;

    @Column(name = "tien_coc")
    private Double tienCoc;

    @Column(name = "con_lai")
    private Double conLai;

    @Column(name = "trang_thai_thanh_toan")
    private String trangThaiThanhToan;

    @Column(name = "ngay_lap")
    private Timestamp ngayLap;

    @ManyToOne
    @JoinColumn(name = "ma_ql_lap")
    private QuanLyEntity quanLyLap;

    public String getMaHoaDon() {
        return maHoaDon;
    }

    public void setMaHoaDon(String maHoaDon) {
        this.maHoaDon = maHoaDon;
    }

    public DonDatSanEntity getDonDatSan() {
        return donDatSan;
    }

    public void setDonDatSan(DonDatSanEntity donDatSan) {
        this.donDatSan = donDatSan;
    }

    public Double getGiaGoc() {
        return giaGoc;
    }

    public void setGiaGoc(Double giaGoc) {
        this.giaGoc = giaGoc;
    }

    public Double getTienGiamGia() {
        return tienGiamGia;
    }

    public void setTienGiamGia(Double tienGiamGia) {
        this.tienGiamGia = tienGiamGia;
    }

    public Double getTongTien() {
        return tongTien;
    }

    public void setTongTien(Double tongTien) {
        this.tongTien = tongTien;
    }

    public Double getTienCoc() {
        return tienCoc;
    }

    public void setTienCoc(Double tienCoc) {
        this.tienCoc = tienCoc;
    }

    public Double getConLai() {
        return conLai;
    }

    public void setConLai(Double conLai) {
        this.conLai = conLai;
    }

    public String getTrangThaiThanhToan() {
        return trangThaiThanhToan;
    }

    public void setTrangThaiThanhToan(String trangThaiThanhToan) {
        this.trangThaiThanhToan = trangThaiThanhToan;
    }

    public Timestamp getNgayLap() {
        return ngayLap;
    }

    public void setNgayLap(Timestamp ngayLap) {
        this.ngayLap = ngayLap;
    }

    public QuanLyEntity getQuanLyLap() {
        return quanLyLap;
    }

    public void setQuanLyLap(QuanLyEntity quanLyLap) {
        this.quanLyLap = quanLyLap;
    }

    // Constructors, getters, setters
}
