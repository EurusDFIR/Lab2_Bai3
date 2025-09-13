package com.example.lab2_bai3.model;

public abstract class Product {
    protected int maSanPham;
    protected String tenSanPham;
    protected double giaGoc;


    public Product(int maSanPham, String tenSanPham, double giaGoc){
        this.maSanPham = maSanPham;
        this.tenSanPham = tenSanPham;
        this. giaGoc= giaGoc;

    }

    public int getMaSanPham(){ return maSanPham;}
    public String getTenSanPham(){ return tenSanPham;}
    public double getGiaGoc(){return giaGoc;    }

    public abstract double tinhGiaBan();

    @Override

    public String toString(){
        return "Ma San Pham: " + this.maSanPham + " - Ten San pham: " + this.tenSanPham + " - Gia goc: " + this.giaGoc;
    }

    public String getTypeLabel() {
        return this instanceof Phone ? "Phone" : "Laptop";
    }

    public String getName() {
        return tenSanPham;
    }

    public int getId() {
        return maSanPham;
    }

    public double getBasePrice() {
        return giaGoc;
    }

    public double getSalePrice() {
        return tinhGiaBan();
    }
}
