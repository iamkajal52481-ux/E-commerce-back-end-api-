package com.example.ECommerceProject2.Service;

import com.example.ECommerceProject2.Model.*;
import com.example.ECommerceProject2.Repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class orderService {

    @Autowired
    private orderRepository orderrepository;

    @Autowired
    private userRepository userrepository;
    @Autowired
    private cartItemRepository cartItemrepository;

    @Autowired
    private productRepository productrepository;

    @Autowired
    private orderItemRepository orderItemrepository;

    public List<Order> getOrdersbyusername(String username) {
        User user= userrepository.findByUsername(username);
        if(user==null)
        {
                throw new RuntimeException("user not found");

        }
        return orderrepository.findByUserId(user.getId());
    }

    public Order placeOrder(String username) {
        User user= userrepository.findByUsername(username);
        if(user==null) {
            throw  new RuntimeException(" user not found");
        }

        List<CartItem> cartItems =cartItemrepository .findByUser(user);
        if (cartItems.isEmpty()) throw new RuntimeException(" cart is empty");
double total=cartItems.stream().mapToDouble(i->i.getProduct().getPrice()*i.getQuantity()).sum();

Order order=new Order();
order.setUser(user);
order.setTotalamount(total);
order.setStatus("pending");
orderrepository.save(order);

for(CartItem items: cartItems)
{
    OrderItem orderItem=new OrderItem();
    orderItem.setOrder(order);
    orderItem.setPrice(items.getProduct().getPrice());
    orderItem.setProduct(items.getProduct());
orderItem.setQuantity(items.getQuantity());
orderItemrepository.save(orderItem);

//deduct the stock
    Product product=items.getProduct();
    product.setStock(product.getStock()- items.getQuantity());
  productrepository.save(product);

  //remove from cart
    cartItemrepository.delete(items);
}
order.setStatus("confirmed");
return orderrepository.save(order);

    }

    public Order getOderById(String name, int orderid) {
        Order order=orderrepository.findById(orderid)
                .orElseThrow(()->new RuntimeException("order not found"));
        if(!order.getUser().getUsername().equals(name))
        {
            throw new RuntimeException("you cannot access another user's order");
        }
        return order;

    }
}
