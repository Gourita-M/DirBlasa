package org.finalproject.dirblasa.service;

import org.finalproject.dirblasa.dto.request.UserUpdateRequest;
import org.finalproject.dirblasa.dto.response.UserResponse;
import org.finalproject.dirblasa.entity.User;

public interface UserService {
     UserResponse getMe(String email);
     UserResponse updateMe(String email, UserUpdateRequest request);

}
