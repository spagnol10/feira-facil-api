package com.aktie.feira.service;

import java.util.List;
import java.util.UUID;

import com.aktie.feira.domain.dtos.user.CompleteRegisterUserDTO;
import com.aktie.feira.domain.dtos.user.PreRegisterUserDTO;
import com.aktie.feira.domain.dtos.user.SimplifiedUserDTO;
import com.aktie.feira.domain.dtos.user.UserDTO;
import com.aktie.feira.domain.enums.EnumTokenCodeType;
import com.aktie.feira.domain.usecases.user.CompleteRegisterUser;
import com.aktie.feira.domain.usecases.user.DisableUser;
import com.aktie.feira.domain.usecases.user.FindCustomers;
import com.aktie.feira.domain.usecases.user.FindUserBy;
import com.aktie.feira.domain.usecases.user.PreRegisterUser;
import com.aktie.feira.domain.usecases.user.ResetPassword;
import com.aktie.feira.domain.usecases.user.SendPhoneToken;
import com.aktie.feira.domain.usecases.user.SimpleRegisterUser;
import com.aktie.feira.domain.usecases.user.UpdateUser;
import com.aktie.feira.domain.usecases.user.ValidateToken;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

/**
 * @author WSpagnol
 */
@ApplicationScoped
public class UserService extends AbstractService {

    @Transactional
    public UserDTO preRegister(PreRegisterUserDTO dto) {
        var preRegister = new PreRegisterUser(pgUserRepo);

        return preRegister.execute(dto);
    }

    @Transactional
    public UserDTO completeRegister(CompleteRegisterUserDTO dto, String userId) {
        var completeRegister = new CompleteRegisterUser(pgUserRepo);

        return completeRegister.execute(dto, findById(userId));
    }

    @Transactional
    public UserDTO simplifiedRegister(SimplifiedUserDTO dto) {
        var simplifiedRegister = new SimpleRegisterUser(pgUserRepo);

        return simplifiedRegister.execute(dto);
    }

    @Transactional
    public UserDTO update(UserDTO dto, String userId) {
        var update = new UpdateUser(pgUserRepo);

        return update.execute(dto, findById(userId));
    }

    @Transactional
    public UserDTO disable(String strId) {
        var disableUser = new DisableUser(pgUserRepo);
        var userDTO = findById(strId);

        return disableUser.execute(userDTO);
    }

    public List<UserDTO> findCustomersByFilters(String name, String document) {
        return new FindCustomers(pgUserRepo).execute(name, document, true);
    }

    public UserDTO findById(String strId) {
        var findUser = new FindUserBy(pgUserRepo);
        var query = List.of(new QueryFieldInfoVO("id", UUID.fromString(strId)));

        return findUser.execute(query, true);
    }

    @Transactional
    public void sendConfirmationToken(String phone) {
        var sendPhoneToken = new SendPhoneToken(pgTokenRepo, pgUserRepo, whatsPhoneTokenRepo);

        sendPhoneToken.execute(phone, EnumTokenCodeType.CREATE_ACC);
    }
    
    @Transactional
    public void sendResetToken(String phone) {
        var sendResetPhoneToken = new SendPhoneToken(pgTokenRepo, pgUserRepo, whatsPhoneTokenRepo);
    
        sendResetPhoneToken.execute(phone, EnumTokenCodeType.RESET_PASSWORD);
    }

    @Transactional
    public void validateToken(String token) {
        new ValidateToken(pgTokenRepo).execute(token);
    }

    @Transactional
    public void resetPassword(String phone, String password, String token) {
        new ValidateToken(pgTokenRepo).execute(token);

        new ResetPassword(pgUserRepo).execute(phone, password);
    }

}
