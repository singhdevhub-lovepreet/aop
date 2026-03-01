package springaop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import springaop.entity.Item;

import java.util.List;

public interface ItemRepository extends JpaRepository<Item, Long> {

    List<Item> findByCategory(String category);

    List<Item> findByNameContainingIgnoreCase(String name);

}
