package vn.iotstar.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.iotstar.entity.DanhGiaBinhLuan;
import vn.iotstar.entity.SanPham;
import vn.iotstar.repository.DanhGiaBinhLuanRepository;
import vn.iotstar.repository.SanPhamRepository;

import java.util.List;
import java.util.Optional;

@Service
public class DanhGiaBinhLuanService {
    @Autowired
    private DanhGiaBinhLuanRepository danhGiaBinhLuanRepository;
    @Autowired
    private SanPhamRepository sanPhamRepository;

    public DanhGiaBinhLuan save(DanhGiaBinhLuan danhGia) {
        if (danhGia.getBinhLuan().length() < 50) {
            throw new IllegalArgumentException("Bình luận phải có ít nhất 50 ký tự");
        }
        DanhGiaBinhLuan savedDanhGia = danhGiaBinhLuanRepository.save(danhGia);
        updateDiemDanhGia(danhGia.getMaSP());
        return savedDanhGia;
    }

    public List<DanhGiaBinhLuan> getByMaSP(String maSP) {
        return danhGiaBinhLuanRepository.findByMaSP(maSP);
    }

    private void updateDiemDanhGia(String maSP) {
        List<DanhGiaBinhLuan> danhGias = danhGiaBinhLuanRepository.findByMaSP(maSP);
        if (!danhGias.isEmpty()) {
            double average = danhGias.stream().mapToDouble(DanhGiaBinhLuan::getDiemDanhGia).average().orElse(0.0);
            Optional<SanPham> sanPhamOpt = sanPhamRepository.findById(maSP);
            sanPhamOpt.ifPresent(sanPham -> {
                sanPham.setDiemDanhGia((float) average);
                sanPhamRepository.save(sanPham);
            });
        }
    }
}