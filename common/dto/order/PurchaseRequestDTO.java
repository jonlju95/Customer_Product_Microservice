package dto.order;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class PurchaseRequestDTO {
    @NotNull
    private UUID productId;
    @NotNull
    private UUID orderId;
}
