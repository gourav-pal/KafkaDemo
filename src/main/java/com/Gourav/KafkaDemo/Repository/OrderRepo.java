package com.Gourav.KafkaDemo.Repository;

import com.Gourav.KafkaDemo.Entity.Order;
import com.Gourav.KafkaDemo.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<Order, Long> {
}
