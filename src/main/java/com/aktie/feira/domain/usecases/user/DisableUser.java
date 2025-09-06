package com.aktie.feira.domain.usecases.user;

import com.aktie.feira.domain.dtos.user.UserDTO;
import com.aktie.feira.domain.mappers.UserMapper;
import com.aktie.feira.domain.repositories.IUserRepository;

/**
 * @author WSpagnol
 */
public class DisableUser {

    private IUserRepository repository;

    public DisableUser(IUserRepository repository) {
        this.repository = repository;
    }

    public UserDTO execute(UserDTO dto) {
        var user = UserMapper.toBO(dto);

        user.handleDisable();

        repository.merge(user);

        return UserMapper.toDTO(user);
    }

}
