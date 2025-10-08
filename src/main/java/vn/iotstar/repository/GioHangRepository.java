package vn.iotstar.repository;



import org.springframework.data.mongodb.repository.MongoRepository;
import vn.iotstar.entity.GioHang;

public interface GioHangRepository extends MongoRepository<GioHang, String> {
    GioHang findByMaKH(String maKH);
}