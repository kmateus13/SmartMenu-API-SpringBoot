package com.smartmenu.SmartMenu_Api.Order;

import com.smartmenu.SmartMenu_Api.Table.TableService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;


    @GetMapping
    public ResponseEntity<List<Order>> getAllOrders(){
        List<Order> orders = orderService.findAll();
        return ResponseEntity.ok(orders);
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody OrderRequest request){
        try {
            Order newOrder = orderService.create(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(newOrder);
        } catch (Exception e) {


            System.out.println("🚨 ERRO DETECTADO PELO JAVA: " + e.getMessage());
            e.printStackTrace();

            return ResponseEntity.badRequest().build();
        }
    }

    @PatchMapping
    public ResponseEntity<Void> updateStatus(@RequestBody OrderUpdateStatusRequest request) {
        try {
            orderService.updateStatus(request.getIds(), request.getStatus());
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            e.printStackTrace(); // Mostra a linha exata do erro
            return ResponseEntity.badRequest().build();
        }
    }


}
