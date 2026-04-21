package dto.order;

import lombok.Data;

import java.sql.Timestamp;
import java.util.UUID;

@Data
public class OrderResponseDTO {
    private UUID orderId;
    private UUID userId;
    private UUID productId;
    private String status;
    private Timestamp createdAt;
}
