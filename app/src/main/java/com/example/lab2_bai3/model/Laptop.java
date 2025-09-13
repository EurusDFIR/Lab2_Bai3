package com.example.lab2_bai3.model;

public class Laptop extends Product{
    private int soThangBaoHanh;

    public Laptop(int maSanPham, String tenSanPham, double giaGoc, int soThangBaoHanh) {
        super(maSanPham, tenSanPham, giaGoc);
        this.soThangBaoHanh = soThangBaoHanh;
    }

    public int getSoThangBaoHanh() {
        return soThangBaoHanh;
    }

    @Override
    public double tinhGiaBan(){
        return this.giaGoc + this.soThangBaoHanh*100000;
    }

    @Override
    public String toString(){
        return super.toString() + " - " + this.soThangBaoHanh;
    }


}
