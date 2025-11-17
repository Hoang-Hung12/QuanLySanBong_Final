package com.ptit.entity;

import javax.persistence.*;
import java.sql.Timestamp;
import java.util.List;

@Entity
@Table(name = "san")
public class SanEntity {

    @Id
    @Column(name = "ma_san")
    private String maSan;

    @Column(name = "ten_san", nullable = false)
    private String tenSan;

    @Column(name = "trang_thai")
    private String trangThai;

    @Column(name = "dia_chi", nullable = false)
    private String diaChi;

    @Column(name = "mo_ta")
    private String moTa;

    @Column(name = "anh_chinh")
    private String anhChinh;

    @ManyToOne
    @JoinColumn(name = "ma_loai_san")
    private LoaiSanEntity loaiSan;

    @OneToMany(mappedBy = "san")
    private List<AnhSanEntity> anhList;

    @OneToMany(mappedBy = "san")
    private List<DonDatSanEntity> donDatList;

    public String getMaSan() {
        return maSan;
    }

    public void setMaSan(String maSan) {
        this.maSan = maSan;
    }

    public String getTenSan() {
        return tenSan;
    }

    public void setTenSan(String tenSan) {
        this.tenSan = tenSan;
    }

    public String getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(String trangThai) {
        this.trangThai = trangThai;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    public String getAnhChinh() {
        return anhChinh;
    }

    public void setAnhChinh(String anhChinh) {
        this.anhChinh = anhChinh;
    }

    public LoaiSanEntity getLoaiSan() {
        return loaiSan;
    }

    public void setLoaiSan(LoaiSanEntity loaiSan) {
        this.loaiSan = loaiSan;
    }

    public List<AnhSanEntity> getAnhList() {
        return anhList;
    }

    public void setAnhList(List<AnhSanEntity> anhList) {
        this.anhList = anhList;
    }

    public List<DonDatSanEntity> getDonDatList() {
        return donDatList;
    }

    public void setDonDatList(List<DonDatSanEntity> donDatList) {
        this.donDatList = donDatList;
    }

}
