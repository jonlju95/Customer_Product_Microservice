package dto.order;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class ActivationRequestDTO {
    @NotNull
    private UUID userId;

    @NotBlank
    private String activationCode;
}
