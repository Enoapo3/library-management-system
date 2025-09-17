package com.turkcell.intro.web.dto.category.response;

public class CreatedCategoryResponse {

    private int id;
    private String name;

    public CreatedCategoryResponse() {
    }

    public CreatedCategoryResponse(int id, String name) {
        this.id = id;
        this.name = name;
    }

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
