package springaop.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import springaop.dao.ItemDaoImpl;
import springaop.dao.ItemDaoInterface;
import springaop.dto.ItemRequestDto;
import springaop.dto.ItemResponseDto;
import springaop.entity.Item;
import springaop.repository.ItemRepository;
import springaop.utils.ItemConverter;

import java.util.List;
import java.util.Optional;

@Service
public class ItemService {

    private final ItemDaoInterface itemDao;

    @Autowired
    public ItemService(ItemDaoImpl itemDao) {
        this.itemDao = itemDao;
    }

    public List<ItemResponseDto> getAllItems() {
//        return itemRepository.findAll(); // itemDAO
        return null;
    }

    public ItemResponseDto getItemById(Long id) {
//        return itemRepository.findById(id).orElse(null);
        return null;
    }

    public List<ItemResponseDto> getItemsByCategory(String category) {
//        return itemRepository.findByCategory(category);
        return null;
    }

    public List<ItemResponseDto> searchItems(String name) {
//        return itemRepository.findByNameContainingIgnoreCase(name);
        return null;
    }

    public ItemResponseDto addItem(ItemRequestDto item) {
//        return itemRepository.save(item);
        return null;
    }

    public ItemResponseDto getItemByName(String name) throws RuntimeException{ // ItemNotFoundException extends RuntimeException
        Optional<Item> itemOpt = itemDao.findItemByName(name);
        if(itemOpt.isEmpty()){
            throw new RuntimeException("item not found");
        }
        Item itemFound = itemOpt.get();
        return ItemConverter.ItemToItemResponseDto(itemFound);
    }
}
