package vn.iotstar.entity;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Document(collection = "DiaChiGiaoHang")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DiaChiGiaoHang {
    @Id
    private String maDiaChi;

    private String maKH; // Khóa ngoại tham chiếu đến KhachHang

    @NotBlank(message = "Địa chỉ không được để trống")
    private String diaChi;
}