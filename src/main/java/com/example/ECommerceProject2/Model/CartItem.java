package com.example.ECommerceProject2.Model;

import jakarta.persistence.*;

@Entity

public class CartItem {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  int id;
  @ManyToOne
  @JoinColumn(name="user_id")
  private User user;
  @ManyToOne
  private Product product;
    private int quantity;



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public User getUser() {
        return this.user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
