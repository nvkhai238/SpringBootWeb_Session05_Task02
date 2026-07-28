package com.example.student_management.service.impl;

import com.example.student_management.dto.response.CourseResponse;
import com.example.student_management.dto.response.PageResponse;
import com.example.student_management.entity.Course;
import com.example.student_management.repository.CourseRepository;
import com.example.student_management.service.CourseService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

// Lop trien khai cac nghiep vu cua CourseService
@Service
public class CourseServiceImpl implements CourseService {

    // Inject CourseRepository de truy cap co so du lieu
    private final CourseRepository courseRepository;

    // Constructor injection thay the @RequiredArgsConstructor cua Lombok
    public CourseServiceImpl(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    // Lay danh sach khoa hoc co phan trang va sap xep
    @Override
    public PageResponse<CourseResponse> getPagedCourses(int page, int size, String sortBy, Sort.Direction direction) {

        // Safety check: neu page < 0 thi tu dong dieu chinh ve 0, khong throw exception
        if (page < 0) {
            page = 0;
        }

        // Xac dinh truong de sap xep:
        // Neu sortBy khong duoc truyen (null hoac rong) thi mac dinh sap xep theo id
        String sortField = (sortBy == null || sortBy.isBlank()) ? "id" : sortBy;

        // Tao doi tuong Sort tu sortField va direction
        Sort sort = Sort.by(direction, sortField);

        // Tao doi tuong Pageable tu page, size va sort
        Pageable pageable = PageRequest.of(page, size, sort);

        // Goi findAll(Pageable) tu JpaRepository de lay du lieu phan trang
        // Ket qua tra ve la Page<Course>
        Page<Course> coursePage = courseRepository.findAll(pageable);

        // Map tu Page<Course> sang Page<CourseResponse> su dung ky thuat map DTO
        // Page.map() cho phep bien doi tung phan tu trong Page
        Page<CourseResponse> responsePage = coursePage.map(this::mapToResponse);

        // Chuyen doi sang PageResponse de tra ve cho frontend
        return PageResponse.<CourseResponse>builder()
                .items(responsePage.getContent())
                .page(responsePage.getNumber())
                .size(responsePage.getSize())
                .totalItems(responsePage.getTotalElements())
                .totalPages(responsePage.getTotalPages())
                .last(responsePage.isLast())
                .build();
    }

    // Phuong thuc map tu entity Course sang DTO CourseResponse
    private CourseResponse mapToResponse(Course course) {
        return new CourseResponse(
                course.getId(),
                course.getTitle(),
                course.getDescription(),
                course.getInstructor(),
                course.getPrice(),
                course.getCreatedAt()
        );
    }
}
