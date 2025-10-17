package se331.lab.entity;

import lombok.*;
import se331.lab.rest.security.user.Role;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserAUTHDTO {
    private Long id;
    private String username;
    private String name;          // ไว้โชว์บน navbar (จะ map จาก firstname/lastname หรือ username)
    private List<Role> roles;   // ["ROLE_USER", "ROLE_ADMIN"]
}
