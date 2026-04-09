package model;

/**
 *
 * @author Ánh Baby
 */
public class KhachHang {

    private int id;
    private String maKS;
    private String hoTen;
    private String gioiTinh;
//    private Boolean gioiTinh;
    private String dienThoai;

    public KhachHang() {
    }

    public KhachHang(int id, String maKS, String hoTen, String gioiTinh, String dienThoai) {
        this.id = id;
        this.maKS = maKS;
        this.hoTen = hoTen;
        this.gioiTinh = gioiTinh;
        this.dienThoai = dienThoai;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMaKS() {
        return maKS;
    }

    public void setMaKS(String maKS) {
        this.maKS = maKS;
    }

    public String getHoTen() {
        return hoTen;
    }

    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public String getDienThoai() {
        return dienThoai;
    }

    public void setDienThoai(String dienThoai) {
        this.dienThoai = dienThoai;
    }

    @Override
    public String toString() {
        return "KhachHang{" + "id=" + id + ", maKS=" + maKS + ", hoTen=" + hoTen + ", gioiTinh=" + gioiTinh + ", dienThoai=" + dienThoai + '}';
    }

}
