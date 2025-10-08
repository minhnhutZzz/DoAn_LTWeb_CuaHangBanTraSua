package vn.iotstar.entity;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;



@Document(collection = "VanChuyen")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VanChuyen {
    @Id
    private String maVC;

    private String maDH; // Khóa ngoại tham chiếu đến DonHang

    @NotBlank(message = "Phương thức vận chuyển không được để trống")
    private String phuongThucVC;

    @NotNull(message = "Phí ship không được để trống")
    @Positive(message = "Phí ship phải là số dương")
    private Float phiShip;

    @NotBlank(message = "Trạng thái giao không được để trống")
    private String trangThaiGiao;
}