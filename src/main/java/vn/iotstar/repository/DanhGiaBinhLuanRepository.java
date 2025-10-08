package vn.iotstar.repository;



import org.springframework.data.mongodb.repository.MongoRepository;
import vn.iotstar.entity.DanhGiaBinhLuan;

import java.util.List;

public interface DanhGiaBinhLuanRepository extends MongoRepository<DanhGiaBinhLuan, String> {
    List<DanhGiaBinhLuan> findByMaSP(String maSP);
}