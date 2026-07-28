package com.example.student_management.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// Wrapper chung boc tat ca response tra ve cho client
// Su dung Generic de co the boc bat ky kieu du lieu nao
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse<T> {

    // Ma trang thai HTTP hoac ma nghiep vu
    private int status;

    // Thong diep mo ta ket qua
    private String message;

    // Du lieu tra ve (co the la List, Page, Object,...)
    private T data;

    // Phuong thuc tien ich tao response thanh cong
    public static <T> ApiResponse<T> success(T data) {
        return ApiResponse.<T>builder()
                .status(200)
                .message("Thanh cong")
                .data(data)
                .build();
    }

    // Phuong thuc tien ich tao response that bai
    public static <T> ApiResponse<T> error(int status, String message) {
        return ApiResponse.<T>builder()
                .status(status)
                .message(message)
                .data(null)
                .build();
    }
}
