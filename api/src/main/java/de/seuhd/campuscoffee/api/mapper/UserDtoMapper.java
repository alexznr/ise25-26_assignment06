package de.seuhd.campuscoffee.api.mapper;

import de.seuhd.campuscoffee.api.dtos.UserDto;
import de.seuhd.campuscoffee.domain.model.User;
import org.mapstruct.Mapper;

/**
 * MapStruct mapper for converting between API DTOs and domain models.
 * This mapper handles the translation between the {@link UserDto} API DTO and the 
 * {@link User} domain model.
 */

@Mapper(componentModel = "spring")
public interface UserDtoMapper {
    User toDomain(UserDto source);
    UserDto fromDomain(User source);
}