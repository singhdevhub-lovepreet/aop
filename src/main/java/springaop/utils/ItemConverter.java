package springaop.utils;

import springaop.dto.ItemRequestDto;
import springaop.dto.ItemResponseDto;
import springaop.entity.Item;

public class ItemConverter {

    public static ItemResponseDto ItemToItemResponseDto(Item item){
        return ItemResponseDto.builder()
                .name(item.getName())
                .price(item.getPrice()).build();
    }

}
