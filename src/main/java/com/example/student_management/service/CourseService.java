package com.example.student_management.service;

import com.example.student_management.dto.response.CourseResponse;
import com.example.student_management.dto.response.PageResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;

// Interface dinh nghia cac nghiep vu lien quan den Course
public interface CourseService {

    // Lay danh sach khoa hoc co phan trang va sap xep
    // page: so trang (bat dau tu 0)
    // size: so phan tu moi trang
    // sortBy: ten truong dung de sap xep (co the null hoac rong)
    // direction: chieu sap xep ASC hoac DESC
    PageResponse<CourseResponse> getPagedCourses(int page, int size, String sortBy, Sort.Direction direction);
}
