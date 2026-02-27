package com.smartmenu.SmartMenu_Api.Category;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/category")
public class CategoryController {
    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public ResponseEntity<List<Category>> getAllCategories() {
        List<Category> categories = categoryService.findAll();

        return ResponseEntity.ok((categories));
    }

    @PostMapping
    public ResponseEntity<Object> createCategory(@RequestBody Category category){
        try{
            Category savedCategory = categoryService.create(category);

            return  ResponseEntity.status(HttpStatus.CREATED).body(savedCategory);
        } catch (IllegalArgumentException e){
          return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
