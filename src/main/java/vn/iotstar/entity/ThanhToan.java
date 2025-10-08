package vn.iotstar.entity;



import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


import java.util.Date;

@Document(collection = "ThanhToan")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ThanhToan {
    @Id
    private String maTT;

    private String maDH; // Khóa ngoại tham chiếu đến DonHang

    @NotBlank(message = "Phương thức thanh toán không được để trống")
    private String phuongThucTT;

    @NotNull(message = "Ngày thanh toán không được để trống")
    private Date ngayThanhToan;

    @NotBlank(message = "Trạng thái không được để trống")
    private String trangThai;
}