package springaop.dao;

import springaop.entity.Item;

import java.util.Optional;

public interface ItemDaoInterface {

    Optional<Item> findItemByName(String name);

}
