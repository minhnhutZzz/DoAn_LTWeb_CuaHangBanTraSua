package vn.iotstar.entity;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;



@Document(collection = "ChiTietDonHang")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChiTietDonHang {
    @Id
    private String maDH; // Khóa ngoại tham chiếu đến DonHang

    private String maSP; // Khóa ngoại tham chiếu đến SanPham

    @NotNull(message = "Số lượng không được để trống")
    @Positive(message = "Số lượng phải là số dương")
    private Integer soLuong;

    @NotNull(message = "Đơn giá không được để trống")
    @Positive(message = "Đơn giá phải là số dương")
    private Float donGia;

    private String size;

    private Float mucDuong;

    private Float mucDa;
}