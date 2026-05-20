package gem.dto;

import gem.models.GemOrigin;
import gem.models.GemTreatment;
import jakarta.validation.constraints.*;
import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class GemStoneRequest {
    @NotBlank(message = "Gem code is required")
    @Size(min = 3, max = 20, message = "Gem code must be between 3 and 20 characters")
    private String gemCode;

    @NotNull(message = "Gem type is required")
    private String type;

    @NotBlank(message = "Color is required")
    private String color;

    @NotNull
    @DecimalMin(value = "0.01", message = "Carat weight must be less than 0.01")
    private Double caratWeight;

    @NotNull(message = "origin is required")
    private GemOrigin origin;

    @NotNull(message = "treatment is required")
    private GemTreatment treatment;

    @NotNull
    @DecimalMin(value = "0.01", message = "Price per carat must be greater than 0.01")
    private Double pricePerCarat;

    @NotNull
    @Min(value = 0, message = "Stock quantity must be greater than or equal to 0")
    private Integer stockQuantity;

    @NotBlank
    @Size(Max = 1000)
    private String description;

    private boolean certified;
}
