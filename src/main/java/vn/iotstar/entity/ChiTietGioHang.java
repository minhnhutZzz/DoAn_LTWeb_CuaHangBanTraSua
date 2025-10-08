package vn.iotstar.entity;



import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "ChiTietGioHang")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChiTietGioHang {
    @Id
    private String maCTGH; // Khóa ngoại tham chiếu đến
    private String maGH;

    private String maSP; // Khóa ngoại tham chiếu đến SanPham

    @NotNull(message = "Số lượng không được để trống")
    @Positive(message = "Số lượng phải là số dương")
    private Integer soLuong;

    private String size;

    private Float mucDuong;

    private Float mucDa;
}
