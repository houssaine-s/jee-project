package org.course.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CourseDto {
    private Long id;

    @NotBlank(message = "Label is required")
    private String label;

    @NotNull(message = "Hours is required")
    @Min(value = 1, message = "Hours must be at least 1")
    private Integer hours;
}
