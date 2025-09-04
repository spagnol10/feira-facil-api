package com.aktie.feira.domain.usecases.user;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mockStatic;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import com.aktie.feira.domain.dtos.user.SimplifiedUserDTO;
import com.aktie.feira.domain.dtos.user.UserDTO;
import com.aktie.feira.domain.entities.UserBO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.enums.EnumGender;
import com.aktie.feira.domain.enums.EnumRole;
import com.aktie.feira.domain.mappers.UserMapper;
import com.aktie.feira.domain.repositories.IUserRepository;
import com.aktie.feira.domain.utils.Utils;
import com.aktie.feira.domain.vo.UuidVO;
import com.aktie.feira.infra.utils.exception.AktieException;

import jakarta.annotation.PostConstruct;

class SimpleRegisterUserTest {

    private IUserRepository repository = Mockito.mock(IUserRepository.class);
    private SimpleRegisterUser simpleRegisterUser = new SimpleRegisterUser(repository);
    private UserBO userBO = new UserBO.Builder()
            .withId(new UuidVO("123e4567-e89b-12d3-a456-426614174000"))
            .withName("João Doi")
            .withEmail("john.doe@example.com")
            .withDocument("123456789")
            .withGender(EnumGender.MALE)
            .withRole(EnumRole.CUSTOMER)
            .withPassword("password123")
            .withPhoneNumber("1234567890")
            .build();

    @PostConstruct
    void setUp() {
        mockStatic(Utils.class);
        mockStatic(UserMapper.class);

        when(Utils.encryptData(anyString())).thenAnswer(invocation -> invocation.getArgument(0));
    }

    @Test
    void testExecuteSuccess() {
        SimplifiedUserDTO dto = new SimplifiedUserDTO();

        dto.setPhone("45991341155");
        dto.setName("João Doi");

        when(repository.findFirstBy(anyList())).thenReturn(null);
        when(repository.create(any(UserBO.class))).thenReturn(userBO);

        UserDTO result = simpleRegisterUser.execute(dto);

        assertNotNull(result);
        assertEquals("João Doi", result.getName());
        verify(repository, times(1)).findFirstBy(anyList());
        verify(repository, times(1)).create(any(UserBO.class));
    }

    @Test
    void testExecuteEmailIsNull() {
        SimplifiedUserDTO dto = new SimplifiedUserDTO();

        AktieException exception = assertThrows(AktieException.class, () -> simpleRegisterUser.execute(dto));

        assertEquals(EnumErrorCode.CAMPO_OBRIGATORIO.getKey(), exception.getErrorCode());
        assertEquals("O campo Telefone é obrigatório!", exception.getMessage());
        verify(repository, never()).findFirstBy(anyList());
    }

    @Test
    void testExecuteEmailInUse() {
        SimplifiedUserDTO dto = new SimplifiedUserDTO();
        dto.setPhone("45991341155");

        when(repository.findFirstBy(anyList())).thenReturn(userBO);

        AktieException exception = assertThrows(AktieException.class, () -> simpleRegisterUser.execute(dto));

        assertEquals(EnumErrorCode.TELEFONE_EM_USO.getKey(), exception.getErrorCode());
        verify(repository, times(1)).findFirstBy(anyList());
        verify(repository, never()).create(any(UserBO.class));
    }
}