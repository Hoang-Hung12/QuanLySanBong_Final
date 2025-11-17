package com.ptit.entity;


import javax.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "anh_san")
public class AnhSanEntity {

    @Id
    @Column(name = "ma_anh")
    private String maAnh;

    @Column(name = "duong_dan_anh", nullable = false)
    private String duongDanAnh;

    @Column(name = "chu_thich")
    private String chuThich;

    @ManyToOne
    @JoinColumn(name = "ma_san")
    private SanEntity san;

    public String getMaAnh() {
        return maAnh;
    }

    public void setMaAnh(String maAnh) {
        this.maAnh = maAnh;
    }

    public String getDuongDanAnh() {
        return duongDanAnh;
    }

    public void setDuongDanAnh(String duongDanAnh) {
        this.duongDanAnh = duongDanAnh;
    }

    public String getChuThich() {
        return chuThich;
    }

    public void setChuThich(String chuThich) {
        this.chuThich = chuThich;
    }

    public SanEntity getSan() {
        return san;
    }

    public void setSan(SanEntity san) {
        this.san = san;
    }
}
