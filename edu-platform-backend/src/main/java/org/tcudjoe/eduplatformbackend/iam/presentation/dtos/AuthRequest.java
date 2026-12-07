package org.tcudjoe.eduplatformbackend.iam.presentation.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Builder
@Data
@AllArgsConstructor
public class AuthRequest {
    private String username;
    private String password;
}
