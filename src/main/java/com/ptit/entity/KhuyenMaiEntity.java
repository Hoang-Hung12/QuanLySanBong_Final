package com.ptit.entity;


import javax.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "khuyen_mai")
public class KhuyenMaiEntity {

    @Id
    @Column(name = "ma_km")
    private String maKm;

    @Column(name = "ma_code", nullable = false, unique = true)
    private String maCode;

    @Column(name = "loai_khuyen_mai", nullable = false)
    private String loaiKhuyenMai;

    @Column(name = "gia_tri", nullable = false)
    private Double giaTri;

    @Column(name = "giam_toi_da")
    private Double giamToiDa;

    @Column(name = "don_toi_thieu")
    private Double donToiThieu;

    @Column(name = "ngay_het_han", nullable = false)
    private Date ngayHetHan;

    @Column(name = "con_han")
    private Boolean conHan;

    @OneToMany(mappedBy = "khuyenMai")
    private List<DonDatSanEntity> donDatList;

    public String getMaKm() {
        return maKm;
    }

    public void setMaKm(String maKm) {
        this.maKm = maKm;
    }

    public String getMaCode() {
        return maCode;
    }

    public void setMaCode(String maCode) {
        this.maCode = maCode;
    }

    public String getLoaiKhuyenMai() {
        return loaiKhuyenMai;
    }

    public void setLoaiKhuyenMai(String loaiKhuyenMai) {
        this.loaiKhuyenMai = loaiKhuyenMai;
    }

    public Double getGiaTri() {
        return giaTri;
    }

    public void setGiaTri(Double giaTri) {
        this.giaTri = giaTri;
    }

    public Double getGiamToiDa() {
        return giamToiDa;
    }

    public void setGiamToiDa(Double giamToiDa) {
        this.giamToiDa = giamToiDa;
    }

    public Double getDonToiThieu() {
        return donToiThieu;
    }

    public void setDonToiThieu(Double donToiThieu) {
        this.donToiThieu = donToiThieu;
    }

    public Date getNgayHetHan() {
        return ngayHetHan;
    }

    public void setNgayHetHan(Date ngayHetHan) {
        this.ngayHetHan = ngayHetHan;
    }

    public Boolean getConHan() {
        return conHan;
    }

    public void setConHan(Boolean conHan) {
        this.conHan = conHan;
    }

    public List<DonDatSanEntity> getDonDatList() {
        return donDatList;
    }

    public void setDonDatList(List<DonDatSanEntity> donDatList) {
        this.donDatList = donDatList;
    }

    // Constructors, getters, setters
}
