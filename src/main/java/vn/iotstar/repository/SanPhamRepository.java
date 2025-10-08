package vn.iotstar.repository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import vn.iotstar.entity.SanPham;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SanPhamRepository extends MongoRepository<SanPham, String> {
    List<SanPham> findTop10ByOrderBySoLuongBanDesc(); // Lấy 10 sản phẩm có soLuongBan cao nhất
    Page<SanPham> findAll(Pageable pageable);
    Page<SanPham> findByDanhmuc(String danhmuc, Pageable pageable); // Lọc theo danh mục với phân trang


}