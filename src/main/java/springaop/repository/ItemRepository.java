package springaop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import springaop.entity.Item;

import java.util.List;

@Repository
public interface ItemRepository extends JpaRepository<Item, Long> {

    List<Item> findByCategory(String category);

    Item findByNameContainingIgnoreCase(String name); // SELECT * from item where name = "apple" LIMIT 1;

    // ORMs

}
