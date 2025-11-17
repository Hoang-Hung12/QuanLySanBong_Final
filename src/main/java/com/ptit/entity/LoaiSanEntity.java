package com.ptit.entity;

import javax.persistence.*;
import java.sql.Time;
import java.sql.Timestamp;
import java.util.List;

@Entity
@Table(name = "loai_san")
public class LoaiSanEntity {

    @Id
    @Column(name = "ma_loai_san")
    private String maLoaiSan;

    @Column(name = "ten_loai_san", nullable = false)
    private String tenLoaiSan;

    @Column(name = "so_nguoi")
    private Integer soNguoi;

    @Column(name = "gio_mo_cua", nullable = false)
    private Time gioMoCua;

    @Column(name = "gio_dong_cua", nullable = false)
    private Time gioDongCua;

    @Column(name = "gia_gio_thuong", nullable = false)
    private Double giaGioThuong;

    @Column(name = "gia_gio_cao_diem", nullable = false)
    private Double giaGioCaoDiem;

    @Column(name = "gio_bat_dau_cao_diem")
    private Time gioBatDauCaoDiem;

    @Column(name = "gio_ket_thuc_cao_diem")
    private Time gioKetThucCaoDiem;

    @OneToMany(mappedBy = "loaiSan")
    private List<SanEntity> sanList;

    public String getMaLoaiSan() {
        return maLoaiSan;
    }

    public void setMaLoaiSan(String maLoaiSan) {
        this.maLoaiSan = maLoaiSan;
    }

    public String getTenLoaiSan() {
        return tenLoaiSan;
    }

    public void setTenLoaiSan(String tenLoaiSan) {
        this.tenLoaiSan = tenLoaiSan;
    }

    public Integer getSoNguoi() {
        return soNguoi;
    }

    public void setSoNguoi(Integer soNguoi) {
        this.soNguoi = soNguoi;
    }

    public Time getGioMoCua() {
        return gioMoCua;
    }

    public void setGioMoCua(Time gioMoCua) {
        this.gioMoCua = gioMoCua;
    }

    public Time getGioDongCua() {
        return gioDongCua;
    }

    public void setGioDongCua(Time gioDongCua) {
        this.gioDongCua = gioDongCua;
    }

    public Double getGiaGioThuong() {
        return giaGioThuong;
    }

    public void setGiaGioThuong(Double giaGioThuong) {
        this.giaGioThuong = giaGioThuong;
    }

    public Double getGiaGioCaoDiem() {
        return giaGioCaoDiem;
    }

    public void setGiaGioCaoDiem(Double giaGioCaoDiem) {
        this.giaGioCaoDiem = giaGioCaoDiem;
    }

    public Time getGioBatDauCaoDiem() {
        return gioBatDauCaoDiem;
    }

    public void setGioBatDauCaoDiem(Time gioBatDauCaoDiem) {
        this.gioBatDauCaoDiem = gioBatDauCaoDiem;
    }

    public Time getGioKetThucCaoDiem() {
        return gioKetThucCaoDiem;
    }

    public void setGioKetThucCaoDiem(Time gioKetThucCaoDiem) {
        this.gioKetThucCaoDiem = gioKetThucCaoDiem;
    }

    public List<SanEntity> getSanList() {
        return sanList;
    }

    public void setSanList(List<SanEntity> sanList) {
        this.sanList = sanList;
    }

    // Constructors, getters, setters
}
