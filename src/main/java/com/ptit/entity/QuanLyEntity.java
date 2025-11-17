package com.ptit.entity;

import javax.persistence.*;
import java.sql.Timestamp;

@Entity
@Table(name = "quan_ly")
public class QuanLyEntity {

    @Id
    @Column(name = "ma_ql")
    private String maQl;

    @OneToOne
    @JoinColumn(name = "ma_ql")
    private TaiKhoanEntity taiKhoan;

    public String getMaQl() {
        return maQl;
    }

    public void setMaQl(String maQl) {
        this.maQl = maQl;
    }

    public TaiKhoanEntity getTaiKhoan() {
        return taiKhoan;
    }

    public void setTaiKhoan(TaiKhoanEntity taiKhoan) {
        this.taiKhoan = taiKhoan;
    }

    // Constructors, getters, setters
}
