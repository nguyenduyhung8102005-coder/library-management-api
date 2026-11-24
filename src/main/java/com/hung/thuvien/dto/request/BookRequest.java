package com.hung.thuvien.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookRequest {
    @NotBlank(message = "Tên sách không được để trống")
    @Size(max = 200, message = "Tên sách tối đa 200 ký tự")
    private String title;

    @NotBlank(message = "Tác giả không được để trống")
    private String author;

    @NotNull(message = "Số trang là bắt buộc")
    @Positive(message = "Số trang phải lớn hơn 0")
    private Integer pages;
}
