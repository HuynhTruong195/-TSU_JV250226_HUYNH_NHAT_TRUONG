package ex.webapp.Model.Dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.NotBlank;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class FoodDto {

    @NotBlank(message = "Tên không được trống")
    private String foodName;

    @NotBlank(message = "Nguyên liệu không được trống")
    private String ingredients;

    @NotBlank(message = "Các bước thực hiện không đuợc trống")
    private String instructions;

    @Min(value = 0, message = "Thời gian chuẩn bị phải lớn hơn 0")
    @NotNull(message = "Thời gian chuẩn bị không để trống")
    private Integer prepTime;

    @Min(value = 0,message = "Thời gian nấu không để trống")
    private Integer cookTime;

    @NotNull(message = "Ảnh món ăn không để trống")
    private MultipartFile file;


    private Boolean status = true;


}
