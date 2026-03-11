package com.lksmart.api.service.user;

import java.util.List;

import com.lksmart.api.dto.user.UserCreateDTO;
import com.lksmart.api.dto.user.UserResponseDTO;
import com.lksmart.api.dto.user.UserUpdateDTO;

public interface UserService {

    UserResponseDTO create(UserCreateDTO dto);

    UserResponseDTO update(Long id, UserUpdateDTO dto);

    void delete(Long id);

    UserResponseDTO getById(Long id);

    List<UserResponseDTO> getAll();

}
