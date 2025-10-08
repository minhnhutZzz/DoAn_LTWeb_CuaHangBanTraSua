package vn.iotstar.dto;

import lombok.Data;
import vn.iotstar.entity.ChiTietGioHang;

@Data
public class ChiTietGioHangWithPrice extends ChiTietGioHang {
    private Float gia;

    public ChiTietGioHangWithPrice() {
        super();
    }

    public ChiTietGioHangWithPrice(ChiTietGioHang chiTiet) {
        super.setMaCTGH(chiTiet.getMaCTGH());
        super.setMaGH(chiTiet.getMaGH());
        super.setMaSP(chiTiet.getMaSP());
        super.setSoLuong(chiTiet.getSoLuong());
        super.setSize(chiTiet.getSize());
        super.setMucDuong(chiTiet.getMucDuong());
        super.setMucDa(chiTiet.getMucDa());
    }

    public Float getGia() {
        return gia;
    }

    public void setGia(Float gia) {
        this.gia = gia;
    }
}

