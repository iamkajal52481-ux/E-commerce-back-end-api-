package com.example.ECommerceProject2.Service;

import com.example.ECommerceProject2.Model.CartItem;
import com.example.ECommerceProject2.Model.Product;
import com.example.ECommerceProject2.Model.User;
import com.example.ECommerceProject2.Repository.cartItemRepository;
import com.example.ECommerceProject2.Repository.productRepository;
import com.example.ECommerceProject2.Repository.userRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class cartService {
@Autowired
    private userRepository userrepository;
@Autowired
    private productRepository productrepository;
@Autowired
    private cartItemRepository cartitemrepository;

public CartItem addToCart( int productid,int quantity,String username)
{
    User user= userrepository.findByUsername(username);
    if(user==null) {
        throw  new RuntimeException(" user not found");
    }
    Optional<Product> product= Optional.ofNullable(productrepository.findById(productid).
            orElseThrow(() -> new RuntimeException(" product not found")));

   if(product.get().getStock()<=quantity)
   {
       throw new RuntimeException("not enough stock");
   }

   CartItem cartItem=new CartItem();
   cartItem.setUser(user);
   cartItem.setProduct(product.get());
   cartItem.setQuantity(quantity);

    return  cartitemrepository.save(cartItem);
}

public Optional<CartItem> getCartItems(String username)
{
    User user=userrepository.findByUsername(username);
    if(user==null)
    {
        throw  new RuntimeException(" user not found");
    }
    return  cartitemrepository.findById(user.getId());
}
public void removeCart(String username,int cartid)
{
    CartItem item=cartitemrepository.findById(cartid).orElseThrow(()->new RuntimeException("cart item not found"));

    if(!item.getUser().getUsername().equals(username))
    {
        throw new RuntimeException("you cannot delete another's cart");
    }
cartitemrepository.deleteById(cartid);
}
public CartItem updateQuantity(String username,int cartid,int quantity)
{
    CartItem item= cartitemrepository.findById(cartid)
            .orElseThrow(()->new RuntimeException("item not found"));
    if(!item.getUser().getUsername().equals(username))
    {
       throw  new RuntimeException("you cannot modify another's cart");
    }

    item.setQuantity(quantity);
   return cartitemrepository.save(item);
}
/*
public double calculateTotal(String username)
{
    List<CartItem> items=getCartItems(username);
    return items.stream()
            .mapToDouble(i->i.getProduct().getPrice()*i.getQuantity())
            .sum();
}

 */

}

