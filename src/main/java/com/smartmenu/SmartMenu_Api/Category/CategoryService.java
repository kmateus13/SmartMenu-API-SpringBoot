package com.smartmenu.SmartMenu_Api.Category;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> findAll(){
        return categoryRepository.findAll();
    }

    public Category create(Category category){
        if(category.getName() == null || category.getName().trim().isEmpty()){
            throw new IllegalArgumentException("O nome da categoria não pode estar vazio");
        }

        return  categoryRepository.save(category);
    }
}
