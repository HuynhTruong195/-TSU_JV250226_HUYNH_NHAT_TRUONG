package ex.webapp.Service.Imp;

import ex.webapp.Model.Dto.FoodDto;
import ex.webapp.Model.Entity.Food;
import ex.webapp.Repository.FoodRepository;
import ex.webapp.Service.FoodService;
import ex.webapp.Service.UploadFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FoodServiceImp  implements FoodService {
    @Autowired
    FoodRepository foodRepository;

    @Autowired
    UploadFileService uploadFileService;

    @Override
    public List<Food> findAll() {
        return foodRepository.findAll();
    }

    @Override
    public Food findById(int foodId) {
        return foodRepository.findById(foodId);
    }

    @Override
    public Boolean save(FoodDto foodDto) {
        String imageUrl = uploadFileService.uploadFile(foodDto.getFile());
        Food food = new Food(
                foodDto.getFoodName(),
                foodDto.getIngredients(),
                foodDto.getInstructions(),
                foodDto.getPrepTime(),
                foodDto.getCookTime(),
                imageUrl, true);
        return foodRepository.save(food);
    }

    @Override
    public Boolean update(FoodDto foodDto) {

        String imageUrl = uploadFileService.uploadFile(foodDto.getFile());
        Food food = new Food(
                foodDto.getFoodName(),
                foodDto.getIngredients(),
                foodDto.getInstructions(),
                foodDto.getPrepTime(),
                foodDto.getCookTime(),
                imageUrl, true);
        return foodRepository.update(food);
    }


    @Override
    public Boolean delete(int foodId) {
      return   foodRepository.delete(foodId);
    }

    @Override
    public List<Food> findByName(String foodName) {
        return foodRepository.findByName(foodName);
    }
}
