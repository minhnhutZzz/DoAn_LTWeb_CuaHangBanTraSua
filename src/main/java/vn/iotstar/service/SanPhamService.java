package vn.iotstar.service;



import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import vn.iotstar.entity.SanPham;
import vn.iotstar.repository.SanPhamRepository;
import org.springframework.beans.factory.annotation .Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SanPhamService {
    @Autowired
    private SanPhamRepository sanPhamRepository;

    public SanPham getSanPhamById(String maSP) {
        return sanPhamRepository.findById(maSP)
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại"));
    }

    public Page<SanPham> getSanPhamByDanhMuc(String danhmuc, int page, int size) {
        return sanPhamRepository.findByDanhmuc(danhmuc, PageRequest.of(page, size));
    }

    public SanPham save(SanPham sanPham) {
        return sanPhamRepository.save(sanPham);
    }

    public List<SanPham> getTop10SanPhamBanChay() {
        return sanPhamRepository.findTop10ByOrderBySoLuongBanDesc();
    }
    public Page<SanPham> getSanPhamPhanTrang(int page, int size) {
        return sanPhamRepository.findAll(PageRequest.of(page, size,
                Sort.by("ngayTao").descending() // Sắp xếp theo ngày tạo (mới nhất)
                        .and(Sort.by("soLuongBan").descending()) // Sắp xếp theo số lượng bán
                        .and(Sort.by("diemDanhGia").descending()) // Sắp xếp theo điểm đánh giá
                        .and(Sort.by("luotYeuThich").descending()))); // Sắp xếp theo lượt yêu thích
    }
}