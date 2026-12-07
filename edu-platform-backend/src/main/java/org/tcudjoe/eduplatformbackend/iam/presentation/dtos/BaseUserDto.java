package org.tcudjoe.eduplatformbackend.iam.presentation.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.experimental.SuperBuilder;

import javax.management.relation.Role;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@SuperBuilder
@NoArgsConstructor
public class BaseUserDto {
    @NonNull
    private UUID userId;
    @NonNull
    private String email;
    @NonNull
    private String username;
    @NonNull
    private String password;
    @NonNull
    private Role role;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
