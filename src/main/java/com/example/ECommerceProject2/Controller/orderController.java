package com.example.ECommerceProject2.Controller;

import com.example.ECommerceProject2.Model.Order;
import com.example.ECommerceProject2.Service.orderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/order")
public class  orderController {

    @Autowired
    private orderService orderservice;

//place the order
    @PostMapping("/place")
    public ResponseEntity<?> placeOrder(Authentication auth)
    {
Order order= orderservice.placeOrder(auth.getName());
return new ResponseEntity<>("order has been placed", HttpStatus.OK);
    }
    //view my all orders
    @GetMapping("/my-orders")
    public List<Order> getMyOrders()
    {
        Authentication auth= SecurityContextHolder.getContext().getAuthentication();
return orderservice.getOrdersbyusername(auth.getName());
    }
    //view your individual order
@GetMapping("/{orderid}")
    public Order getByOrderId(Authentication auth,@PathVariable int orderid)
{
    return orderservice.getOderById(auth.getName(),orderid);
}

}




























