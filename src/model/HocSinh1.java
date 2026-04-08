/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package model;

/**
 *
 * @author Ánh Baby
 */
public class HocSinh1 {

    private String maHS;
    private String tenHS;
    private String nganh;
    private boolean gioiTinh;
    private double diemTB;

    public HocSinh1() {
    }

    public HocSinh1(String maHS, String tenHS, String nganh, boolean gioiTinh, double diemTB) {
        this.maHS = maHS;
        this.tenHS = tenHS;
        this.nganh = nganh;
        this.gioiTinh = gioiTinh;
        this.diemTB = diemTB;
    }

    public String getMaHS() {
        return maHS;
    }

    public void setMaHS(String maHS) {
        this.maHS = maHS;
    }

    public String getTenHS() {
        return tenHS;
    }

    public void setTenHS(String tenHS) {
        this.tenHS = tenHS;
    }

    public String getNganh() {
        return nganh;
    }

    public void setNganh(String nganh) {
        this.nganh = nganh;
    }

    public boolean isGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(boolean gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public double getDiemTB() {
        return diemTB;
    }

    public void setDiemTB(double diemTB) {
        this.diemTB = diemTB;
    }

    @Override
    public String toString() {
        return "HocSinh{" + "maHS=" + maHS + ", tenHS=" + tenHS + ", nganh=" + nganh + ", gioiTinh=" + gioiTinh + ", diemTB=" + diemTB + '}';
    }

}
