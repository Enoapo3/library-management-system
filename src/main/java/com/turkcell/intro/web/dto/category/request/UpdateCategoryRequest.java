package com.turkcell.intro.web.dto.category.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class UpdateCategoryRequest {
    @NotNull(message = "Kategori id gerekli!")
    @Positive(message = "Kategori id pozitif olmalıdır!")
    private int id;

    @NotBlank(message = "Kategori ismi gerekli!")
    @Size(min = 2, max = 200, message = "Kategori ismi 2 ile 200 karakter arasında olabilir.")
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
}