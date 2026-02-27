package com.smartmenu.SmartMenu_Api.Order;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long> {
    List<Order> findByTable_Id(Long tableId);
    List<Order> findByStatusNot(OrderStatus status);
}
