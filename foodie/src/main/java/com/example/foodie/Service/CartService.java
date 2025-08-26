package com.example.foodie.Service;

import com.example.foodie.Entity.CartItem;
import com.example.foodie.Entity.User;
import com.example.foodie.Entity.pizza;
import com.example.foodie.Repo.CartItemRepository;
import com.example.foodie.Repo.PizzaRepository;
import com.example.foodie.Repo.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CartService {
    private final CartItemRepository cartRepo;
    private final UserRepository userRepo;
    private final PizzaRepository pizzaRepo;

    public CartService(CartItemRepository cartRepo, UserRepository userRepo, PizzaRepository pizzaRepo) {
        this.cartRepo = cartRepo;
        this.userRepo = userRepo;
        this.pizzaRepo = pizzaRepo;
    }
    public CartItem addToCart(String username, Long pizzaId, int qty) {
        User user = userRepo.findByUsername(username).orElseThrow();
        pizza pizza = pizzaRepo.findById(pizzaId).orElseThrow();
        var existing = cartRepo.findByUserAndPizza(user, pizza);
        if (existing.isPresent()) {
            CartItem ci = existing.get();
            ci.setQuantity(ci.getQuantity() + qty);
            return cartRepo.save(ci);
        }
        CartItem ci = CartItem.builder().user(user).pizza(pizza).quantity(qty).build();
        return cartRepo.save(ci);
    }

    public List<CartItem> list(String username) {
        User user = userRepo.findByUsername(username).orElseThrow();
        return cartRepo.findByUser(user);
    }

    public void removeOne(String username, Long pizzaId) {
        User user = userRepo.findByUsername(username).orElseThrow();
        pizza pizza = pizzaRepo.findById(pizzaId).orElseThrow();
        cartRepo.deleteByUserAndPizza(user, pizza);
    }
}
