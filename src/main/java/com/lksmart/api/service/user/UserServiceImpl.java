package com.lksmart.api.service.user;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.lksmart.api.dto.user.UserCreateDTO;
import com.lksmart.api.dto.user.UserResponseDTO;
import com.lksmart.api.dto.user.UserUpdateDTO;
import com.lksmart.api.entity.Role;
import com.lksmart.api.entity.User;
import com.lksmart.api.exception.ResourceNotFoundException;
import com.lksmart.api.mapper.UserMapper;
import com.lksmart.api.repository.RoleRepository;
import com.lksmart.api.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;

    @Override
    public UserResponseDTO create(UserCreateDTO dto) {

        Role role = roleRepository.findById(dto.getRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("role not found"));

        User user = new User();

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setRole(role);

        userRepository.save(user);

        return userMapper.toDTO(user);
    }

    @Override
    public UserResponseDTO update(Long id, UserUpdateDTO dto) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("user not found"));

        if (dto.getName() != null) {
            user.setName(dto.getName());
        }

        if (dto.getRoleId() != null) {

            Role role = roleRepository.findById(dto.getRoleId())
                    .orElseThrow(() -> new ResourceNotFoundException("role not found"));

            user.setRole(role);
        }

        userRepository.save(user);

        return userMapper.toDTO(user);
    }

    @Override
    public void delete(Long id) {

        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("user not found");
        }

        userRepository.deleteById(id);
    }

    @Override
    public UserResponseDTO getById(Long id) {

        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("user not found"));

        return userMapper.toDTO(user);
    }

    @Override
    public List<UserResponseDTO> getAll() {

        return userRepository.findAll()
                .stream()
                .map(userMapper::toDTO)
                .collect(Collectors.toList());
    }
}
