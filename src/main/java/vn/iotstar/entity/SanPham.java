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


@Document(collection = "SanPham")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SanPham {
    @Id
    private String maSP;

    @NotBlank(message = "Tên sản phẩm không được để trống")
    private String tenSP;

    @NotBlank(message = "Mô tả không được để trống")
    private String moTa;

    @NotNull(message = "Giá không được để trống")
    @Positive(message = "Giá phải là số dương")
    private Float gia;

    @NotBlank(message = "Đường dẫn hình ảnh không được để trống")
    private String hinhAnh;

    @NotBlank(message = "Trạng thái không được để trống")
    private String trangThai;

    @NotNull(message = "Số lượng bán không được để trống")
    @Positive(message = "Số lượng bán phải là số dương")
    private Integer soLuongBan;

    @NotNull(message = "Ngày tạo không được để trống")
    private Date ngayTao; // Sản phẩm mới

    @NotNull(message = "Điểm đánh giá không được để trống")
    @Positive(message = "Điểm đánh giá phải là số dương")
    private Float diemDanhGia; // Sản phẩm được đánh giá cao

    @NotNull(message = "Số lượt yêu thích không được để trống")
    @Positive(message = "Số lượt yêu thích phải là số dương")
    private Integer luotYeuThich; // Sản phẩm được yêu thích

    @NotBlank(message = "Danh mục không được để trống")
    private String danhmuc; // Thêm trường danh mục
}