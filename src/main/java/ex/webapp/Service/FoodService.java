package ex.webapp.Service;

import ex.webapp.Model.Dto.FoodDto;
import ex.webapp.Model.Entity.Food;

import java.util.List;

public interface FoodService {
    List<Food> findAll();
    Food findById(int foodId);
   Boolean save(FoodDto foodDto);
   Boolean update(FoodDto foodDto);
   Boolean delete(int foodId);
   List<Food> findByName(String foodName);
}
