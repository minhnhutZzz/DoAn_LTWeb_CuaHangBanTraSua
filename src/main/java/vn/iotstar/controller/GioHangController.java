package vn.iotstar.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.iotstar.dto.ChiTietGioHangWithPrice;
import vn.iotstar.entity.ChiTietGioHang;
import vn.iotstar.service.GioHangService;

import java.util.List;

@RestController
@RequestMapping("/api/gio-hang")
public class GioHangController {
    @Autowired
    private GioHangService gioHangService;

    @GetMapping
    public ResponseEntity<List<ChiTietGioHangWithPrice>> getGioHang(@RequestParam String maKH) {
        List<ChiTietGioHangWithPrice> gioHang = gioHangService.getGioHang(maKH);
        return ResponseEntity.ok(gioHang);
    }

    @PostMapping("/add")
    public ResponseEntity<ChiTietGioHang> addToGioHang(
            @RequestParam String maKH,
            @RequestParam String maSP,
            @RequestParam Integer soLuong,
            @RequestParam(required = false) String size,
            @RequestParam(required = false) Float mucDuong,
            @RequestParam(required = false) Float mucDa) {
        ChiTietGioHang chiTiet = gioHangService.addToGioHang(maKH, maSP, soLuong, size, mucDuong, mucDa);
        return ResponseEntity.ok(chiTiet);
    }

    @DeleteMapping("/remove")
    public ResponseEntity<Void> removeFromGioHang(@RequestParam String maKH, @RequestParam String maCTGH) {
        gioHangService.removeFromGioHang(maKH, maCTGH);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/update")
    public ResponseEntity<ChiTietGioHang> updateGioHang(
            @RequestParam String maKH,
            @RequestParam String maCTGH,
            @RequestParam(required = false) Integer soLuong,
            @RequestParam(required = false) String size,
            @RequestParam(required = false) Float mucDuong,
            @RequestParam(required = false) Float mucDa) {
        ChiTietGioHang chiTiet = gioHangService.updateGioHang(maKH, maCTGH, soLuong, size, mucDuong, mucDa);
        return ResponseEntity.ok(chiTiet);
    }
}