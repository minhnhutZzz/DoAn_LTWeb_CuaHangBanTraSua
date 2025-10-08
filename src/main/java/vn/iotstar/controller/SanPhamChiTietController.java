package vn.iotstar.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.iotstar.entity.DanhGiaBinhLuan;
import vn.iotstar.entity.SanPham;
import vn.iotstar.service.DanhGiaBinhLuanService;
import vn.iotstar.service.SanPhamService;

import java.util.List;

@RestController
@RequestMapping("/api/san-pham")
public class SanPhamChiTietController {
    @Autowired
    private SanPhamService sanPhamService;
    @Autowired
    private DanhGiaBinhLuanService danhGiaBinhLuanService;

    @GetMapping("/{maSP}")
    public ResponseEntity<SanPhamChiTietResponse> getSanPhamChiTiet(@PathVariable String maSP) {
        SanPham sanPham = sanPhamService.getSanPhamById(maSP);
        List<DanhGiaBinhLuan> danhGias = danhGiaBinhLuanService.getByMaSP(maSP);
        SanPhamChiTietResponse response = new SanPhamChiTietResponse(sanPham, danhGias);
        return ResponseEntity.ok(response);
    }
}

// DTO để trả về dữ liệu
class SanPhamChiTietResponse {
    private SanPham sanPham;
    private List<DanhGiaBinhLuan> danhGias;

    public SanPhamChiTietResponse(SanPham sanPham, List<DanhGiaBinhLuan> danhGias) {
        this.sanPham = sanPham;
        this.danhGias = danhGias;
    }

    // Getters
    public SanPham getSanPham() { return sanPham; }
    public List<DanhGiaBinhLuan> getDanhGias() { return danhGias; }
}