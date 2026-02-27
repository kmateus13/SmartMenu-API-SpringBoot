package com.smartmenu.SmartMenu_Api.Table;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TableService {

    @Autowired
    private  TableRepository tableRepository;

    public List<RestaurantTable> findAll(){
        return tableRepository.findAll();
    }

    public RestaurantTable findyById(Long id){
        Optional<RestaurantTable> table = tableRepository.findById(id);

        return table.orElseThrow(() -> new RuntimeException("Mesa não encontrada"));
    }

    public RestaurantTable create(RestaurantTable table){
        return tableRepository.save(table);
    }

}
