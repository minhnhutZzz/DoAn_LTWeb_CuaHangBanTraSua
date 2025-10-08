package vn.iotstar.controller;

import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import vn.iotstar.entity.SanPham;
import vn.iotstar.service.SanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/san-pham")
public class SanPhamController {
    @Autowired
    private SanPhamService sanPhamService;

    @PostMapping
    public ResponseEntity<SanPham> createSanPham(@Valid @RequestBody SanPham sanPham) {
        SanPham savedSanPham = sanPhamService.save(sanPham); // Giả sử có phương thức save trong service
        return ResponseEntity.ok(savedSanPham);
    }
}