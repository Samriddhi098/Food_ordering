package com.example.foodie.Repo;

import com.example.foodie.Entity.CartItem;
import com.example.foodie.Entity.User;
import com.example.foodie.Entity.pizza;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem,Long> {
    List<CartItem> findByUser(User user);
    Optional<CartItem> findByUserAndPizza(User user, pizza pizza);
    void deleteByUserAndPizza(User user, pizza pizza);
}
