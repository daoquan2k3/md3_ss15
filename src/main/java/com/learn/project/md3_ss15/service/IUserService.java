package com.learn.project.md3_ss15.service;

import com.learn.project.md3_ss15.model.entity.User;
import com.learn.project.md3_ss15.model.response.ApiResponse;

import java.util.Set;

public interface IUserService {
    ApiResponse<User> getCurrentUser();
    ApiResponse<User> changeUserRole(Long userId, Set<String> roleNames) ;

}
