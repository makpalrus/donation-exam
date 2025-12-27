package com.example.demo.services;
import com.example.demo.entity.Category;
import com.example.demo.mapper.CategoryMapper;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
class CategoryServiceTest {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private CategoryMapper categoryMapper;

    @Test
    void getAllCategoriesTest() {
        List<Category> categories = categoryService.getAllCategories();

        Assertions.assertNotNull(categories);
        Assertions.assertNotEquals(0, categories.size());

        for(Category c : categories){
            Assertions.assertNotNull(c.getId());
            Assertions.assertNotNull(c.getName());
        }
    }

    @Test
    void getCategoryByIdTest() {
        Long id = categoryService.getAllCategories().get(0).getId();

        Category category = categoryService.getCategoryById(id);

        Assertions.assertNotNull(category);
        Assertions.assertEquals(id, category.getId());

        Category mock = categoryService.getCategoryById(-1L);
        Assertions.assertNull(mock);
    }

    @Test
    void createCategoryTest() {

        Category category = new Category();
        category.setName("Test Category");
        category.setDescription("Description");

        Category created = categoryService.createCategory(category);

        Assertions.assertNotNull(created);
        Assertions.assertNotNull(created.getId());
        Assertions.assertEquals("Test Category", created.getName());
    }
}
