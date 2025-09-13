package com.example.lab2_bai3.model;

public class Phone extends Product{

    public Phone(int maSanPham, String tenSanPham, double giaGoc ){
        super(maSanPham, tenSanPham, giaGoc);
    }

    @Override
    public double tinhGiaBan(){
        return this.giaGoc + this.giaGoc * 0.1;
    }

}
