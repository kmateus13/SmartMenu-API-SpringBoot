package com.smartmenu.SmartMenu_Api.Table;

import com.smartmenu.SmartMenu_Api.Order.Order;
import com.smartmenu.SmartMenu_Api.Order.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tables")
public class TableController {

    @Autowired
    private TableService tableService;

    @Autowired
    private OrderService orderService;

    @GetMapping
    public ResponseEntity<List<RestaurantTable>>getAllTables(){
        return ResponseEntity.ok(tableService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RestaurantTable>getTableById(@PathVariable Long id){
        try{
            RestaurantTable table = tableService.findyById(id);
            return ResponseEntity.ok(table);
        }catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<RestaurantTable> createTable(@RequestBody RestaurantTable table){
        RestaurantTable createdTable = tableService.create(table);
        return  ResponseEntity.status(HttpStatus.CREATED).body(createdTable);
    }

    @GetMapping("/{id}/orders")
    public ResponseEntity<List<Order>> getOrdersByTable(@PathVariable Long id){
        List<Order> orders = orderService.findByTable(id);
        return ResponseEntity.ok(orders);
    }
}
