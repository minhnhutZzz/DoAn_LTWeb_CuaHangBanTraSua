package vn.iotstar.repository;



import org.springframework.data.mongodb.repository.MongoRepository;
import vn.iotstar.entity.ChiTietGioHang;

import java.util.List;

public interface ChiTietGioHangRepository extends MongoRepository<ChiTietGioHang, String> {
    List<ChiTietGioHang> findByMaGH(String maGH);
    void deleteByMaGHAndMaSP(String maGH, String maSP);
}