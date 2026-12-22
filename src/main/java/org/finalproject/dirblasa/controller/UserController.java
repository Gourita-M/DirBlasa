package org.finalproject.dirblasa.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.finalproject.dirblasa.dto.request.UserUpdateRequest;
import org.finalproject.dirblasa.dto.response.UserResponse;
import org.finalproject.dirblasa.service.UserService;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public UserResponse getMe(
            @AuthenticationPrincipal UserDetails user
    ) {
        return userService.getMe(user.getUsername());
    }

    @PutMapping("/me")
    public UserResponse updateMe(
            @AuthenticationPrincipal UserDetails user,
            @Valid @RequestBody UserUpdateRequest request
    ) {
        return userService.updateMe(user.getUsername(), request);
    }
}
