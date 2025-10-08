package vn.iotstar.entity;



import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


import java.util.Date;

@Document(collection = "DonHang")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DonHang {
    @Id
    private String maDH;

    private String maKH; // Khóa ngoại tham chiếu đến KhachHang

    @NotNull(message = "Ngày đặt không được để trống")
    private Date ngayDat;

    @NotNull(message = "Tổng tiền không được để trống")
    @Positive(message = "Tổng tiền phải là số dương")
    private Float tongTien;

    @NotBlank(message = "Trạng thái không được để trống")
    private String trangThai;

    private String maDiaChi; // Khóa ngoại tham chiếu đến DiaChiGiaoHang
}