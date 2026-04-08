package repository;

import java.sql.*;
import java.util.ArrayList;
import model.HocSinh1;
import util.DbConnection;

/**
 *
 * @author Ánh Baby
 */
public class HocSinhRepository {

    String sql;
    Connection cn;
    PreparedStatement ps;
    ResultSet rs;

    public HocSinhRepository() {
        cn = DbConnection.getConnection();
    }

    public ArrayList<HocSinh1> getAll() {
        ArrayList<HocSinh1> lst = new ArrayList<>();
        try {

            sql = "select MaHS, TenHS, nganh, GioiTinh, DiemTB from HOCSINH";
            ps = cn.prepareStatement(sql);

            rs = ps.executeQuery();

            while (rs.next()) {
                String maSV = rs.getString(1);
                String tenHS = rs.getString(2);
                String nganh = rs.getString(3);
                Boolean gioiTinh = rs.getBoolean(4);
                Double diemTB = rs.getDouble(5);

                lst.add(new HocSinh1(maSV, tenHS, nganh, gioiTinh, diemTB));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return lst;
    }

    public HocSinh1 findByMaSV(String maHSTim) {
        try {

            sql = " select MaHS, TenHS, nganh, GioiTinh, DiemTB \n"
                    + "from HOCSINH\n"
                    + "where MaHS=?";
            ps = cn.prepareStatement(sql);
            ps.setObject(1, maHSTim);

            rs = ps.executeQuery();

            while (rs.next()) {
                String maSV = rs.getString(1);
                String tenHS = rs.getString(2);
                String nganh = rs.getString(3);
                Boolean gioiTinh = rs.getBoolean(4);
                Double diemTB = rs.getDouble(5);

                return new HocSinh1(maSV, tenHS, nganh, gioiTinh, diemTB);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    public int updateHocSinh(HocSinh1 hs) {
        int row=0;
        try {

            sql = "update HOCSINH\n"
                    + "set TenHS=?, Nganh=?, GioiTinh=?, DiemTB=?\n"
                    + "where MaHS=?";
            ps = cn.prepareStatement(sql);
            
            ps.setObject(5, hs.getMaHS());
            ps.setObject(1, hs.getTenHS());
            ps.setObject(2, hs.getNganh());
            ps.setObject(3, hs.isGioiTinh());
            ps.setObject(4, hs.getDiemTB());
             row = ps.executeUpdate();
//            ps.setObject(1, maHSTdim);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return row;
    }
}
    


