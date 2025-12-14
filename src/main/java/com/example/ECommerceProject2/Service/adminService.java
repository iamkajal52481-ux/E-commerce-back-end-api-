package com.example.ECommerceProject2.Service;

import com.example.ECommerceProject2.Model.Order;
import com.example.ECommerceProject2.Model.OrderItem;
import com.example.ECommerceProject2.Model.Product;
import com.example.ECommerceProject2.Repository.orderItemRepository;
import com.example.ECommerceProject2.Repository.orderRepository;
import com.example.ECommerceProject2.Repository.productRepository;
import com.example.ECommerceProject2.Repository.userRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class adminService {
    @Autowired
    private userRepository userRepository;

    @Autowired
    private productRepository productrepository;
    @Autowired
    private orderRepository orderrepository;
    @Autowired
    private orderItemRepository orderItemrepository;
    public long getTotalUsers() {
        return userRepository.count();
    }

    public long getTotalOrders() {
        return orderrepository.count();
    }

    public double getTotalRevenue() {
        return orderrepository.findAll().stream()
                .mapToDouble(Order::getTotalamount).sum();
    }

    public Map<String, Integer> getInventorySummary() {

        Map<String,Integer> summary=new HashMap<>();
        List<Product> product=productrepository.findAll();
        for (Product product1:product)
        {
            summary.put(product1.getName(),product1.getStock());
        }
        return  summary;
    }

    public List<Map<String,Object>> getTopSellingProducts() {
        //first find the products which has been sold
        Map<String, Integer> productsales = new HashMap<>();

        for (OrderItem item : orderItemrepository.findAll()) {
            String productname = item.getProduct().getName();
            int quantity = item.getQuantity();
            productsales.put(productname, productsales.getOrDefault(productname, 0) + quantity);
        }
        //sort and return top 5
        List<Map<String, Object>> topproducts = productsales.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(5)
                .map(entry ->
                {
                    Map<String, Object> map = new HashMap<>();
                    map.put("productname", entry.getKey());
                    map.put("totalsold", entry.getValue());
                    return map;

                })
                .collect(Collectors.toList());
        return topproducts;
    }
    }

