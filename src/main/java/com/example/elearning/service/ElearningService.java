package com.example.elearning.service;

import com.example.elearning.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class ElearningService {

    public String getCourseDetail(String courseId) {
        if ("NOT_FOUND".equals(courseId)) {
            // Ném ngoại lệ, luồng thực thi bị ngắt và văng ngược lên trên
            // Aspect sẽ bắt được ở đây để ghi log
            // Sau đó Exception tiếp tục bay lên tầng Controller
            throw new ResourceNotFoundException("Không tìm thấy khóa học với ID: " + courseId);
        }
        return "Chi tiết khóa học " + courseId;
    }
}
