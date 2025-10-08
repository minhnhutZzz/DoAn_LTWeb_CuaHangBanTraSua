package vn.iotstar.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.iotstar.dto.ChiTietGioHangWithPrice;
import vn.iotstar.entity.ChiTietGioHang;
import vn.iotstar.entity.GioHang;
import vn.iotstar.entity.SanPham;
import vn.iotstar.repository.ChiTietGioHangRepository;
import vn.iotstar.repository.GioHangRepository;
import vn.iotstar.repository.SanPhamRepository;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GioHangService {
    private static final Logger logger = LoggerFactory.getLogger(GioHangService.class);

    @Autowired
    private GioHangRepository gioHangRepository;
    @Autowired
    private ChiTietGioHangRepository chiTietGioHangRepository;
    @Autowired
    private SanPhamRepository sanPhamRepository;

    public GioHang getOrCreateGioHang(String maKH) {
        GioHang gioHang = gioHangRepository.findByMaKH(maKH);
        if (gioHang == null) {
            gioHang = new GioHang();
            gioHang.setMaKH(maKH);
            gioHang.setNgayTao(new Date());
            gioHang = gioHangRepository.save(gioHang);
            logger.info("Tạo mới giỏ hàng cho maKH: {}", maKH);
        } else {
            logger.info("Tìm thấy giỏ hàng cho maKH: {} với maGH: {}", maKH, gioHang.getMaGH());
        }
        return gioHang;
    }

    public ChiTietGioHang addToGioHang(String maKH, String maSP, Integer soLuong, String size, Float mucDuong, Float mucDa) {
        GioHang gioHang = getOrCreateGioHang(maKH);
        SanPham sanPham = sanPhamRepository.findById(maSP)
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại"));
        ChiTietGioHang chiTiet = new ChiTietGioHang();
        chiTiet.setMaGH(gioHang.getMaGH());
        chiTiet.setMaSP(maSP);
        chiTiet.setSoLuong(soLuong);
        chiTiet.setSize(size);
        chiTiet.setMucDuong(mucDuong);
        chiTiet.setMucDa(mucDa);
        ChiTietGioHang savedChiTiet = chiTietGioHangRepository.save(chiTiet);
        logger.info("Thêm sản phẩm maSP: {} vào giỏ hàng maGH: {} với maCTGH: {}", maSP, gioHang.getMaGH(), savedChiTiet.getMaCTGH());
        return savedChiTiet;
    }

    public void removeFromGioHang(String maKH, String maCTGH) {
        GioHang gioHang = getOrCreateGioHang(maKH);
        Optional<ChiTietGioHang> chiTietOpt = chiTietGioHangRepository.findById(maCTGH);
        if (chiTietOpt.isPresent()) {
            ChiTietGioHang chiTiet = chiTietOpt.get();
            if (chiTiet.getMaGH().equals(gioHang.getMaGH())) {
                chiTietGioHangRepository.deleteById(maCTGH);
                logger.info("Xóa bản ghi maCTGH: {} khỏi giỏ hàng maGH: {}", maCTGH, gioHang.getMaGH());
            } else {
                logger.error("maGH không khớp: {} (giỏ hàng) vs {} (bản ghi)", gioHang.getMaGH(), chiTiet.getMaGH());
                throw new RuntimeException("Bản ghi không thuộc giỏ hàng của khách hàng");
            }
        } else {
            logger.error("Không tìm thấy bản ghi với maCTGH: {}", maCTGH);
            throw new RuntimeException("Bản ghi không tồn tại trong giỏ hàng");
        }
    }

    public ChiTietGioHang updateGioHang(String maKH, String maCTGH, Integer soLuong, String size, Float mucDuong, Float mucDa) {
        GioHang gioHang = getOrCreateGioHang(maKH);
        Optional<ChiTietGioHang> chiTietOpt = chiTietGioHangRepository.findById(maCTGH);
        if (chiTietOpt.isPresent()) {
            ChiTietGioHang chiTiet = chiTietOpt.get();
            if (chiTiet.getMaGH().equals(gioHang.getMaGH())) {
                // Lấy giá trị hiện tại để giữ nguyên nếu không được gửi
                chiTiet.setSoLuong(soLuong != null ? soLuong : chiTiet.getSoLuong());
                chiTiet.setSize(size != null ? size : chiTiet.getSize());
                chiTiet.setMucDuong(mucDuong != null ? mucDuong : chiTiet.getMucDuong());
                chiTiet.setMucDa(mucDa != null ? mucDa : chiTiet.getMucDa());
                return chiTietGioHangRepository.save(chiTiet);
            } else {
                logger.error("maGH không khớp: {} (giỏ hàng) vs {} (bản ghi)", gioHang.getMaGH(), chiTiet.getMaGH());
                throw new RuntimeException("Bản ghi không thuộc giỏ hàng của khách hàng");
            }
        } else {
            logger.error("Không tìm thấy bản ghi với maCTGH: {}", maCTGH);
            throw new RuntimeException("Bản ghi không tồn tại trong giỏ hàng");
        }
    }

    public List<ChiTietGioHangWithPrice> getGioHang(String maKH) {
        GioHang gioHang = getOrCreateGioHang(maKH);
        List<ChiTietGioHang> chiTiets = chiTietGioHangRepository.findByMaGH(gioHang.getMaGH());
        return chiTiets.stream().map(chiTiet -> {
            SanPham sanPham = sanPhamRepository.findById(chiTiet.getMaSP())
                    .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại"));
            ChiTietGioHangWithPrice withPrice = new ChiTietGioHangWithPrice(chiTiet);
            withPrice.setGia(sanPham.getGia());
            return withPrice;
        }).collect(Collectors.toList());
    }
}