package springaop.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;
import lombok.Setter;

@Builder
@Getter
@Setter
public class ItemRequestDto {

    @NonNull
    private String name;

    private double price;

    private String category;

}
