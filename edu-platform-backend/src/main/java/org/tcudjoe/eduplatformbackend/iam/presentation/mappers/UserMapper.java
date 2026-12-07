package org.tcudjoe.eduplatformbackend.iam.presentation.mappers;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.tcudjoe.eduplatformbackend.iam.domain.model.User;
import org.tcudjoe.eduplatformbackend.iam.presentation.dtos.BaseUserDto;
import org.tcudjoe.eduplatformbackend.iam.presentation.dtos.UpdateUserRequest;

@Mapper(componentModel = "spring")
public interface UserMapper {
    BaseUserDto userToUserDto(User user);
    User baseUserDtoToUser(BaseUserDto baseUserDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateUserFromRequest(UpdateUserRequest request, @MappingTarget User user);
}
