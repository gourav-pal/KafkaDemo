package com.Gourav.KafkaDemo.Controller;

import com.Gourav.KafkaDemo.Entity.Order;
import com.Gourav.KafkaDemo.Entity.OrderStatus;
import com.Gourav.KafkaDemo.Entity.User;
import com.Gourav.KafkaDemo.Repository.OrderRepo;
import com.Gourav.KafkaDemo.Repository.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequiredArgsConstructor
public class OrderController {


    private final OrderRepo orderRepo;

    private final UserRepo userRepo;

    @PostMapping("/api/placeOrder/{userId}")
    public Order createOrder(@PathVariable Long userId,  @RequestBody Order order){
            Optional<User>optionalUser =userRepo.findById(userId);
            if(optionalUser.isPresent()){
                User user=optionalUser.get();
                order.setUser(user);
                order.setStatus(OrderStatus.CREATED);
                return orderRepo.save(order);
            }else{
                throw new RuntimeException("User not Found");
            }
    }


    @GetMapping("/api/getOrder")
    public List<Order> getOrder(){
        return orderRepo.findAll();
    }
}
