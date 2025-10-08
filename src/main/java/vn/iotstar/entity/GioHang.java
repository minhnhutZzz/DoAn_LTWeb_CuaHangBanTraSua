package vn.iotstar.entity;


import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;


@Document(collection = "GioHang")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class GioHang {
    @Id
    private String maGH;

    private String maKH; // Khóa ngoại tham chiếu đến KhachHang

    @NotNull(message = "Ngày tạo không được để trống")
    private Date ngayTao;
}