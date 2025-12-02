package de.seuhd.campuscoffee.tests.system;

import de.seuhd.campuscoffee.api.dtos.UserDto;
import de.seuhd.campuscoffee.api.mapper.UserDtoMapper;
import de.seuhd.campuscoffee.domain.model.User;
import de.seuhd.campuscoffee.domain.tests.TestFixtures;
import org.junit.jupiter.api.Test;

import java.util.List;

import static de.seuhd.campuscoffee.tests.SystemTestUtils.Requests.userRequests;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class UsersSystemTests extends AbstractSysTest {
    @Test
    void createUser() {
        User userToCreate = TestFixtures.getUserListForInsertion().getFirst();
        User createdUser = userDtoMapper.toDomain(userRequests.create(List.of(userDtoMapper.fromDomain(userToCreate))).getFirst());

        assertEqualsIgnoringIdAndTimestamps(createdUser, userToCreate);
    }

    @Test
    void getUserById() {
        User userToCreate = TestFixtures.getUserListForInsertion().getFirst();
        UserDto createdUserDto = userRequests.create(List.of(userDtoMapper.fromDomain(userToCreate))).getFirst();
        User retrievedUser = userDtoMapper.toDomain(userRequests.retrieveById(createdUserDto.id()));
        assertEquals(createdUserDto.id(), retrievedUser.id());
        assertEquals(userToCreate.loginName(), retrievedUser.loginName());
    }
    @Test
    void updateUser() {
        User userToCreate = TestFixtures.getUserListForInsertion().getFirst();
        UserDto createdUserDto = userRequests.create(List.of(userDtoMapper.fromDomain(userToCreate))).getFirst();
        
        UserDto updatedUserDto = createdUserDto.toBuilder()
                .firstName("UpdatedFirst")
                .lastName("UpdatedLast")
                .build();
        
        UserDto result = userRequests.update(List.of(updatedUserDto)).getFirst();
        
        assertEquals("UpdatedFirst", result.firstName());
        assertEquals("UpdatedLast", result.lastName());
    }
}