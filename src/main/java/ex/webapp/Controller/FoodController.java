package ex.webapp.Controller;

import com.sun.org.apache.xpath.internal.operations.Mod;
import ex.webapp.Model.Dto.FoodDto;
import ex.webapp.Model.Entity.Food;
import ex.webapp.Repository.FoodRepository;
import ex.webapp.Service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@Controller
@RequestMapping("/foodController")
public class FoodController {

    @Autowired
    private FoodService foodService;

    @GetMapping("/findAll")
    public String findAll(Model model){
        model.addAttribute("foods",foodService.findAll());
        return "foodList";
    }

    @GetMapping("/initCreate")
    public String initCreate(Model model){
        FoodDto foodDto = new FoodDto();
        model.addAttribute("foodDto", foodDto);
        return "foodCreate";
    }

    @PostMapping("/create")
    public String create(@Valid @ModelAttribute(name="foods") FoodDto foodDto,
                         BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return "foodCreate";
        }
        boolean result = foodService.save(foodDto);
        if(result){
            return "redirect:findAll";
        }else {
            return "error";
        }
    }

    @GetMapping("/initUpdate")
    public String initUpdate(@RequestParam int foodId, Model model){
        Food food = foodService.findById(foodId);
        FoodDto foodDto = new FoodDto();
        model.addAttribute("foodDto", foodDto);
        model.addAttribute("food", food);
        return "foodUpdate";
    }

    @PostMapping("/update")
    public String update(@Valid @ModelAttribute(name="foods") FoodDto foodDto
            , BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return "foodUpdate";
        }
        boolean result = foodService.update(foodDto);
        if(result){
            return "redirect:findAll";
        }else  {
            return "error";
        }
    }

    @GetMapping("/delete")
    public String delete(@RequestParam int foodId){
      boolean result =  foodService.delete(foodId);
      if(result){
          return "redirect:findAll";
      }else  {
          return "error";
      }
    }

    @GetMapping("/search")
    public String search(Model model, @RequestParam("keyword") String keyword){
      List<Food> listFood;
      if(keyword != null && !keyword.equals("")){
          listFood = foodService.findByName(keyword);
      }else {
          listFood = foodService.findAll();
      }
      model.addAttribute("foods", listFood);
      model.addAttribute("keyword", keyword);
      return "foodList";
    }
}
