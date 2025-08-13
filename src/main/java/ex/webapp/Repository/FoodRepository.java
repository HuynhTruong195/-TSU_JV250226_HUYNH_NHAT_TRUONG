package ex.webapp.Repository;

import ex.webapp.Model.Entity.Food;

import java.util.List;

public interface FoodRepository {
    List<Food> findAll();
    Food findById(int foodId);
    Boolean save(Food food);
    Boolean update(Food food);
    Boolean delete(int foodId);
    List<Food> findByName(String foodName);
}
