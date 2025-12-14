package com.example.ECommerceProject2.Service;

import com.example.ECommerceProject2.Model.Product;
import com.example.ECommerceProject2.Repository.productRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class productService {
    @Autowired
    private productRepository productrepository;

    public List<Product> getAllProducts() {
        return productrepository.findAll();
    }
    public void saveEntry(Product product)
    {
        productrepository.save(product);
    }
    public String deleteproduct( int id) {
        if(!productrepository.existsById(id))
        {
            return "not found";
        }
      productrepository.deleteById(id);
      return "product deleted successfully with id: " + id;
    }

    public Product updateproduct(int id, Product newproduct)
    {
        Optional<Product> product = productrepository.findById(id);
            if(!product.isPresent())
            {
                throw new RuntimeException("not found");
            }
                    Product oldproduct=product.get();
            oldproduct.setName(newproduct.getName() != null && newproduct.getName().equals("") ? newproduct.getName() : oldproduct.getName());
            oldproduct.setPrice(newproduct.getPrice() == 0 ? oldproduct.getPrice() : newproduct.getPrice());
            oldproduct.setDiscription(newproduct.getDiscription() != null && newproduct.getDiscription().equals("") ? newproduct.getDiscription() : oldproduct.getDiscription());
        return productrepository.save(oldproduct);

    }
}
