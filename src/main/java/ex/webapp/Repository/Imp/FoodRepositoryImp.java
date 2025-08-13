package ex.webapp.Repository.Imp;

import ex.webapp.Model.Entity.Food;
import ex.webapp.Repository.FoodRepository;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;
import java.util.List;

@Repository
public class FoodRepositoryImp implements FoodRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Food> findAll() {
        return entityManager.createQuery("from Food",Food.class).getResultList();
    }

    @Override
    public Food findById(int foodId) {
        return entityManager.find(Food.class,foodId);
    }

    @Override
    @Transactional
    public Boolean save(Food food) {
        try{
            entityManager.persist(food);
            return true;
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    @Transactional
    public Boolean update(Food food) {
        try{
            entityManager.merge(food);
            return true;
        }catch(Exception e){
            e.printStackTrace();
        }
        return false;
    }

    @Override
    @Transactional
    public Boolean delete(int foodId) {
        try{
            entityManager.remove(entityManager.find(Food.class,foodId));
            return true;
        }catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public List<Food> findByName(String foodName) {
        return entityManager.createQuery("from Food p where p.foodName like :foodName",Food.class)
                .setParameter("foodName",foodName)
                .getResultList();
    }
}
