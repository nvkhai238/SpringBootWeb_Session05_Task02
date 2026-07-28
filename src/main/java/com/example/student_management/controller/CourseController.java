package com.example.student_management.controller;

import lombok.RequiredArgsConstructor;
import com.example.student_management.dto.response.ApiResponse;
import com.example.student_management.dto.response.CourseResponse;
import com.example.student_management.dto.response.PageResponse;
import com.example.student_management.service.CourseService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// Controller xu ly cac request lien quan den khoa hoc
@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
public class CourseController {

    // Inject CourseService de goi nghiep vu
    private final CourseService courseService;

    // GET /courses - Lay danh sach khoa hoc co phan trang va sap xep
    // Query parameters:
    //   page      - so trang, mac dinh 0
    //   size      - so phan tu moi trang, mac dinh 10
    //   sortBy    - truong de sap xep, co the khong truyen
    //   direction - chieu sap xep ASC hoac DESC, mac dinh DESC
    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<CourseResponse>>> getCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String sortBy,
            @RequestParam(defaultValue = "DESC") Sort.Direction direction
    ) {
        // Goi service lay du lieu phan trang
        PageResponse<CourseResponse> coursePage = courseService.getPagedCourses(page, size, sortBy, direction);

        // Boc ket qua trong ApiResponse va tra ve HTTP 200
        return ResponseEntity.ok(ApiResponse.success(coursePage));
    }
}
