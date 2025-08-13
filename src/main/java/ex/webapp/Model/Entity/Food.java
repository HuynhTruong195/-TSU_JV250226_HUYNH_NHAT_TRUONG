package ex.webapp.Model.Entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.web.bind.annotation.GetMapping;

import javax.persistence.*;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Food {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="food_id")
    private int foodId;

    @Column(name = "food_name", nullable = false, unique = true, columnDefinition = "varchar(200)")
    private String foodName;

    @Column(name="ingredients", columnDefinition = "text", nullable = false)
    private String ingredients;

    @Column(name="instructions", columnDefinition = "text", nullable = false)
    private String instructions;

    @Column(name = "prep_time", nullable = false, columnDefinition = "int check(prep_time >0)")
    private int prepTime;

    @Column(name = "cook_time", nullable = false, columnDefinition = "int check(cook_time >0)")
    private int cookTime;

    @Column(name = "image_path", columnDefinition = "text", nullable = false)
    private String image;

    @Column(name = "status",columnDefinition = "bit default(1)")
    private boolean status;

    public Food(String foodName, String ingredients, String instructions,
                int prepTime, int cookTime, String image, boolean status) {
        this.foodName = foodName;
        this.ingredients = ingredients;
        this.instructions = instructions;
        this.prepTime = prepTime;
        this.cookTime = cookTime;
        this.image = image;
        this.status = status;
    }
}
