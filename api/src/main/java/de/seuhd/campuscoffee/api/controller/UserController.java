package de.seuhd.campuscoffee.api.controller;

import de.seuhd.campuscoffee.api.dtos.UserDto;
import de.seuhd.campuscoffee.api.mapper.UserDtoMapper;
import de.seuhd.campuscoffee.domain.model.User;
import de.seuhd.campuscoffee.domain.ports.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Users", description = "Operations related to user management.")
@Controller
@RequestMapping("/api/users")
@Slf4j
@RequiredArgsConstructor
public class UserController {
private final UserService userService;
    private final UserDtoMapper userDtoMapper;
    @GetMapping
    public ResponseEntity<List<UserDto>> getAllUsers() {
        List<User> users = userService.getAll();
        List<UserDto> userDtos = users.stream()
                .map(userDtoMapper::fromDomain)
                .toList();
        return ResponseEntity.ok(userDtos);
    }
    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id) {
        User user = userService.getById(id);
        UserDto userDto = userDtoMapper.fromDomain(user);
        return ResponseEntity.ok(userDto);
    }
    @GetMapping("/filter")
    public ResponseEntity<UserDto> getUserByLoginName(@RequestParam("login_name") String loginName) {
        User user = userService.getByLoginName(loginName);
        UserDto userDto = userDtoMapper.fromDomain(user);
        return ResponseEntity.ok(userDto);
    }
    @PostMapping
    public ResponseEntity<UserDto> createUser(@RequestBody UserDto userDto) {
        User user = userDtoMapper.toDomain(userDto);
        User createdUser = userService.upsert(user);
        UserDto createdUserDto = userDtoMapper.fromDomain(createdUser);
        return ResponseEntity.ok(createdUserDto);
    }
    @PutMapping("/{id}")
    public ResponseEntity<UserDto> updateUser(@PathVariable Long id, @RequestBody UserDto userDto) {
        User user = userDtoMapper.toDomain(userDto).toBuilder().id(id).build();
        User updatedUser = userService.upsert(user);
        UserDto updatedUserDto = userDtoMapper.fromDomain(updatedUser);
        return ResponseEntity.ok(updatedUserDto);
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
