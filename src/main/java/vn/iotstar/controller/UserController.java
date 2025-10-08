package vn.iotstar.controller;


import vn.iotstar.entity.SanPham;
import vn.iotstar.service.SanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    private SanPhamService sanPhamService;

    @GetMapping("/san-pham-theo-danh-muc")
    public ResponseEntity<Page<SanPham>> getSanPhamTheoDanhMuc(
            @RequestParam String danhmuc,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Page<SanPham> sanPhamPage = sanPhamService.getSanPhamByDanhMuc(danhmuc, page, size);
        return ResponseEntity.ok(sanPhamPage);
    }

    @GetMapping("/san-pham-trang-chu")
    public ResponseEntity<Page<SanPham>> getSanPhamTrangChu(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size) {
        Page<SanPham> sanPhamPage = sanPhamService.getSanPhamPhanTrang(page, size);
        return ResponseEntity.ok(sanPhamPage);
    }
}