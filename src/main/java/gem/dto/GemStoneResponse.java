package gem.dto;

import gem.models.GemType;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class GemStoneResponse {

    private Long id;
    private String gemcode;
    private GemType type;
    private String color;
    private Double caratWeight;
    private String origin;
    private String treatment;
    private Double pricePerCarat;
    private Integer stockQuantity;
    private String description;
    private boolean certified;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;



}
