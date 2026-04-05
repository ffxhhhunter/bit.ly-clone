package ly.bit.clone.user.web.controller;

import ly.bit.clone.user.service.UserService;
import ly.bit.clone.user.web.dto.UserResponse;
import ly.bit.clone.user.entity.User;
import ly.bit.clone.user.web.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class RestUserController {
    private final UserService userService;
    private final UserMapper userMapper;

    @GetMapping("/{userId}")
    public ResponseEntity<UserResponse> getById(@PathVariable("userId") UUID userId) {
        User foundUser = userService.getById(userId);
        UserResponse userResponse = userMapper.toResponse(foundUser);
        return ResponseEntity.ok(userResponse);
    }
}
