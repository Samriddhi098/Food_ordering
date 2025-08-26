package com.example.foodie.Repo;

import com.example.foodie.Entity.pizza;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PizzaRepository extends JpaRepository<pizza,Long> {
}
