package com.example.demo.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    private int id;

    @NotBlank(message = "Ten san pham khong duoc de trong")
    private String name;

    @Length(min = 0, max = 200, message = "Ten hinh anh khong qua 200 ky tu")
    private String image;

    @NotNull(message = "Gia san pham khong duoc de trong")
    @Min(value = 1, message = "Gia san pham khong duoc nho hon 1")
    @Max(value = 99999999, message = "Gia san pham khong duoc lon hon 99999999")
    private Long price;

    @NotNull(message = "Danh muc khong duoc de trong")
    private Category category;
}
