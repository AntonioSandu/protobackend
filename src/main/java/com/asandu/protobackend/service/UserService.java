package com.asandu.protobackend.service;

import com.asandu.protobackend.dto.request.UserRequestDTO;
import com.asandu.protobackend.dto.response.UserResponseDTO;
import com.asandu.protobackend.entity.UserEntity;
import com.asandu.protobackend.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponseDTO> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .toList();
    }

    public UserResponseDTO createUser(UserRequestDTO requestDTO) {

        UserEntity user = new UserEntity(
                requestDTO.getUsername(),
                requestDTO.getEmail(),
                requestDTO.getAge(),
                requestDTO.getCity(),
                requestDTO.getRole()
        );

        UserEntity savedUser = userRepository.save(user);

        return mapToResponseDTO(savedUser);
    }

    public UserResponseDTO updateUser(Long id, UserRequestDTO requestDTO) {

        UserEntity existingUser = userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "User not found"
                ));

        existingUser.setUsername(requestDTO.getUsername());
        existingUser.setEmail(requestDTO.getEmail());
        existingUser.setAge(requestDTO.getAge());
        existingUser.setCity(requestDTO.getCity());
        existingUser.setRole(requestDTO.getRole());

        UserEntity updatedUser = userRepository.save(existingUser);

        return mapToResponseDTO(updatedUser);
    }

    public void deleteUser(Long id) {

        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "User not found"
            );
        }

        userRepository.deleteById(id);
    }

    private UserResponseDTO mapToResponseDTO(UserEntity user) {
        return new UserResponseDTO(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getAge(),
                user.getCity(),
                user.getRole()
        );
    }
}
