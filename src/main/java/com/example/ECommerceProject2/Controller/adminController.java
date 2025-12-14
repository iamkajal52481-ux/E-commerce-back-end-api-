package com.example.ECommerceProject2.Controller;

import com.example.ECommerceProject2.Model.Order;
import com.example.ECommerceProject2.Model.User;
import com.example.ECommerceProject2.Repository.orderRepository;
import com.example.ECommerceProject2.Service.adminService;
import com.example.ECommerceProject2.Service.userService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
public class adminController {

    @Autowired
    private adminService adminservice;
    @Autowired
    private userService userservice;

    @Autowired
    private orderRepository orderrepository;

    //view all the users
    @GetMapping("/getAll")
    public List<User> getallusers()
    {
        return userservice.getall();
    }

    //get the total users
    @GetMapping("/total-users")
    public long totalusers()
    {
        return adminservice.getTotalUsers();
    }

    //get the total of orders
    @GetMapping("/total-orders")
    public long totalOrders()
    {
        return  adminservice.getTotalOrders();
    }

    //total amount of money earned from selling goods or services
    @GetMapping("/total-revenue")
    public double totalRevenue()
    {
        return  adminservice.getTotalRevenue();
    }

    //stock of products
    @GetMapping("/inventory")
    public Map<String,Integer> inventorySummary()
    {
        return  adminservice.getInventorySummary();
    }
//top selling products
    @GetMapping("/top")
    public List<Map<String, Object>> topSellingProducts()
    {
        return adminservice.getTopSellingProducts();
    }

    //get all the orders
    @GetMapping("/all-orders")
    public List<Order> getAllOrders()
    {
        return orderrepository.findAll();
    }

    //update the order status
    @PutMapping("/update-status/{orderid}")
    public ResponseEntity<?> updteOrderstatus(@PathVariable int orderid, @RequestParam String status)
{
    Order order=orderrepository.findById(orderid)
            .orElseThrow(()-> new RuntimeException("order not found"));
    order.setStatus(status);
    orderrepository.save(order);
    return new ResponseEntity<>("order status updated to " + status ,HttpStatus.OK);
}

}


