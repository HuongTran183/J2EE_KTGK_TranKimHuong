package com.example.courseregistration_trankimhuong.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CourseForm {

    @NotBlank(message = "Ten hoc phan khong duoc de trong")
    private String name;

    @NotBlank(message = "Hinh anh khong duoc de trong")
    private String image;

    @NotNull(message = "So tin chi khong duoc de trong")
    @Min(value = 1, message = "So tin chi phai >= 1")
    private Integer credits;

    @NotBlank(message = "Giang vien khong duoc de trong")
    private String lecturer;

    @NotNull(message = "Danh muc khong duoc de trong")
    private Long categoryId;
}

