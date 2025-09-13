package dev.thoisana.Spring_Validation_Demo.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentRequestDto {
    @NotBlank(message = "Name cannot be blank!")
    @Size(min = 2, max = 20, message = "Name must be 2-20 characters")
    private String studentName;

    @NotNull(message = "Mark is required!")
    @Min(value = 0, message = "Mark must be between 0 to 100!")
    @Max(value = 100, message = "Mark must be between 0 to 100!")
    private Integer marks;
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid!")
    private String email;
    @NotBlank(message = "Mobile number can't be blank!")
    @Pattern(regexp = "\\d{10}$",message = "Mobile number must be of 10-digit Number!")
    private String mobile;

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public Integer getMarks() {
        return marks;
    }

    public void setMarks(Integer marks) {
        this.marks = marks;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }
}
