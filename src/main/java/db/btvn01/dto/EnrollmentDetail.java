package db.btvn01.dto;

import db.btvn01.model.Course;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentDetail {
    private Long id;
    private String studentName;
    private Course course;
}