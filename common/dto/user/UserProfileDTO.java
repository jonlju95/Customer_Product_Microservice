package dto.user;

import lombok.Data;

import java.util.UUID;

@Data
public class UserProfileDTO {
    private UUID id;
    private String email;
    private String firstName;
    private String lastName;
}
