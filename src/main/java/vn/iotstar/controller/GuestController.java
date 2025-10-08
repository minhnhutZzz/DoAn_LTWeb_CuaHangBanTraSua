package vn.iotstar.controller;



import vn.iotstar.entity.SanPham;
import vn.iotstar.service.SanPhamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/guest")
public class GuestController {
    @Autowired
    private SanPhamService sanPhamService;

    @GetMapping("/top10-san-pham-ban-chay")
    public ResponseEntity<List<SanPham>> getTop10SanPhamBanChay() {
        List<SanPham> top10SanPham = sanPhamService.getTop10SanPhamBanChay();
        return ResponseEntity.ok(top10SanPham);
    }
}