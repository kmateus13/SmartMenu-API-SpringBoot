package com.smartmenu.SmartMenu_Api.Product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public List<Product> findAll(Long categoryId){
        if(categoryId != null){
            return productRepository.findByCategory_Id(categoryId);
        }
        return productRepository.findAll();
    }

    public Product create(Product product){
        return  productRepository.save(product);
    }

}
