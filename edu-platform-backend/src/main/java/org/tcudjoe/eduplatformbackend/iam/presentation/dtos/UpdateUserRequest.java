package org.tcudjoe.eduplatformbackend.iam.presentation.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.tcudjoe.eduplatformbackend.iam.domain.model.enums.RoleEnum;

@Data
@NoArgsConstructor
public class UpdateUserRequest {
    private String email;
    private String firstname;
    private String lastname;
    private RoleEnum role;
    private Boolean enabled;
    private Boolean archived;
}
