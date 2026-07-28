package com.example.student_management.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

// Lop wrapper cho phan trang, giup format lai du lieu tra ve cho frontend
// Thay the viec tra ve truc tiep class Page cua Spring Data
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PageResponse<T> {
    private List<T> items;
    private int page;
    private int size;
    private long totalItems;
    private int totalPages;
    private boolean last;
}
