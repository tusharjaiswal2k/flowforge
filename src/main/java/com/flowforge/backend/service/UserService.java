package com.flowforge.backend.service;

import org.hibernate.exception.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.flowforge.backend.dto.CreateUserRequest;
import com.flowforge.backend.dto.UserResponse;
import com.flowforge.backend.exception.UserAlreadyExistsException;
import com.flowforge.backend.model.User;
import com.flowforge.backend.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public UserResponse createUser(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new UserAlreadyExistsException(request.getEmail());
        }
        User user = new User(request.getName(), request.getEmail());

        User savedUser;

        try {
            savedUser = userRepository.saveAndFlush(user);
        } catch (DataIntegrityViolationException exception) {
            Throwable cause = exception;

            while (cause != null) {
                if (cause instanceof ConstraintViolationException violation
                        && "uk_users_email".equals(violation.getConstraintName())) {

                    throw new UserAlreadyExistsException(
                            request.getEmail());
                }
                cause = cause.getCause();
            }

            throw exception;
        }

        return new UserResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail(),
                savedUser.getCreatedAt(),
                savedUser.getUpdatedAt());
    }
}
