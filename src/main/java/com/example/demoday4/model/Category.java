package com.example.demoday4.model;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Category {
    private int id;
    @NotBlank(message = "Tên danh mục không được để trống!")
    private String name;
}
