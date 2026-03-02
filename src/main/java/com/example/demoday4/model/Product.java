package com.example.demoday4.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import java.beans.ConstructorProperties;

@Getter
@Setter
@AllArgsConstructor
public class Product {
    private int id;
    @NotBlank(message = "Tên sản phẩm không được để trống!")
    private String name;
    @NotNull(message = "Giá sản phẩm không được để trống!")
    @Min(value = 1, message = "Giá sản phẩm phải lớn hơn 0!")
    @Max(value = 9999999999L, message = "Giá sản phẩm phải nhỏ hơn 10 tỷ!")
    private long price;
    private String image;
    private Category category;
}
