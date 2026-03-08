package springaop.dto;

import lombok.*;

@Builder
@NoArgsConstructor
@Getter
@Setter
@AllArgsConstructor
public class ItemResponseDto {

    private String name;
    private double price;
    private String category;


}
