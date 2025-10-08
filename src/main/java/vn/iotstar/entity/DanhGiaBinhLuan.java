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

@Document(collection = "DanhGiaBinhLuan")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DanhGiaBinhLuan {
    @Id
    private String maDG;

    private String maSP; // Khóa ngoại tham chiếu đến SanPham

    private String maKH; // Khóa ngoại tham chiếu đến KhachHang

    @NotNull(message = "Điểm đánh giá không được để trống")
    @Positive(message = "Điểm đánh giá phải là số dương")
    private Float diemDanhGia;

    @NotBlank(message = "Bình luận không được để trống")
    private String binhLuan; // Text, tối thiểu 50 ký tự (kiểm tra trong service)

    private String hinhAnh; // URL hình ảnh/video

    @NotNull(message = "Ngày đánh giá không được để trống")
    private Date ngayDanhGia;
}