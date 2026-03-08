package springaop.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import springaop.entity.Item;
import springaop.repository.ItemRepository;

import java.util.Optional;

@Repository
public class ItemDaoImpl implements ItemDaoInterface{

    private ItemRepository itemRepository;

    @Autowired
    public ItemDaoImpl(ItemRepository itemRepository){
        this.itemRepository = itemRepository;
    }

    @Override
    public Optional<Item> findItemByName(String name){
        return Optional.of(itemRepository.findByNameContainingIgnoreCase(name)); // doesnt throw NPEs
    }

}
