package com.smartmenu.SmartMenu_Api.Order;

import com.smartmenu.SmartMenu_Api.Product.Product;
import com.smartmenu.SmartMenu_Api.Product.ProductRepository;
import com.smartmenu.SmartMenu_Api.Table.RestaurantTable;
import com.smartmenu.SmartMenu_Api.Table.TableRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private TableRepository tableRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    public List<Order> findAll(){
        return orderRepository.findAll();
    }

    public  void notifyFrontend(){
        List<Order> activeOrders = orderRepository.findByStatusNot(OrderStatus.PAID);
        messagingTemplate.convertAndSend("/topic/orders", activeOrders);
    }

    @Transactional
    public  Order create(OrderRequest request){
        RestaurantTable table = tableRepository.findById(request.getTableId())
                .orElseThrow(() -> new RuntimeException("Mesa não encontrada"));

        Order order = new Order();
        order.setTable(table);
        order.setStatus(OrderStatus.WAITING);

        for (OrderItemRequest itemRequest : request.getItems()){
            Product product = productRepository.findById(itemRequest.getProductId())
                    .orElseThrow(() -> new RuntimeException("Produto não encontrado ID: " + itemRequest.getProductId()));

            OrderItem orderItem = new OrderItem();
            orderItem.setQuantity(itemRequest.getQuantity());
            orderItem.setProduct(product);
            orderItem.setOrder(order);

            order.getOrderItems().add(orderItem);
        }

        Order savedOrder = orderRepository.save(order);

        notifyFrontend();

        return  savedOrder;
    }

    @Transactional
    public void updateStatus(List<Long> ids, OrderStatus status){
        List<Order> orders = orderRepository.findAllById(ids);

        if(orders.isEmpty()){
            throw  new RuntimeException("Nenhum pedido encontrado com os IDs informados");
        }

        for(Order order: orders){
            order.setStatus(status);
        }

        orderRepository.saveAll(orders);

        notifyFrontend();
    }

    public  List<Order> findByTable(Long tableId){
        return  orderRepository.findByTable_Id(tableId);
    }
}
