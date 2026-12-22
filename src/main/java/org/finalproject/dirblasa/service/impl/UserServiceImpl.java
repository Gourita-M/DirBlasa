package org.finalproject.dirblasa.service.impl;

import lombok.RequiredArgsConstructor;
import org.finalproject.dirblasa.dto.request.UserUpdateRequest;
import org.finalproject.dirblasa.dto.response.UserResponse;
import org.finalproject.dirblasa.entity.User;
import org.finalproject.dirblasa.exception.UsernameNotFoundException;
import org.finalproject.dirblasa.mapper.UserMapper;
import org.finalproject.dirblasa.repository.UserRepository;
import org.finalproject.dirblasa.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Transactional(readOnly = true)
    @Override
    public UserResponse getMe(String email) {
        return userMapper.toResponse(findUser(email));
    }

    @Override
    public UserResponse updateMe(String email, UserUpdateRequest request) {
        User user = findUser(email);
        userMapper.updateUser(request, user);
        return userMapper.toResponse(userRepository.save(user));
    }

    private User findUser(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found")
                );
    }
}
