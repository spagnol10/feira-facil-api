package com.aktie.feira.domain.entities;

import com.aktie.feira.domain.dtos.user.UserDTO;
import com.aktie.feira.domain.enums.EnumErrorCode;
import com.aktie.feira.domain.enums.EnumRole;
import com.aktie.feira.domain.vo.UuidVO;
import com.aktie.feira.infra.utils.exception.AktieException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserBOTest {

    @Test
    void testBuilderAndValidation() {
        UserBO user = UserBO.builder()
                .withId(new UuidVO("123e4567-e89b-12d3-a456-426614174000"))
                .withName("John Doe")
                .withEmail("john.doe@example.com")
                .withPhoneNumber("45991341155")
                .withRole(EnumRole.ADMIN)
                .build();

        assertNotNull(user.getId());
        assertEquals("John Doe", user.getName());
        assertEquals("john.doe@example.com", user.getEmail());
        assertEquals("45991341155", user.getPhone());
        assertEquals(EnumRole.ADMIN, user.getRole());
    }

    @Test
    void testEncryptAndDecryptSensitiveData() {
        UserBO user = UserBO.builder()
                .withName("John Doe")
                .withEmail("john.doe@example.com")
                .withPhoneNumber("45991341155")
                .withPassword("password123")
                .withRole(EnumRole.CUSTOMER)
                .build();

        user.encryptSensitiveData();
        assertNotEquals("John Doe", user.getName());
        assertNotEquals("john.doe@example.com", user.getEmail());
        assertNotEquals("password123", user.getPassword());
        assertNotEquals("45991341155", user.getPhone());

        user.decryptSensitiveData();
        assertEquals("John Doe", user.getName());
        assertEquals("john.doe@example.com", user.getEmail());
        assertEquals("45991341155", user.getPhone());
        assertEquals("password123", user.getPassword());
    }

    @Test
    void testUpdate() {
        UserBO user = UserBO.builder()
                .withName("John Doe")
                .withPhoneNumber("45991341155")
                .withEmail("john.doe@example.com")
                .withRole(EnumRole.CUSTOMER)
                .build();

        UserDTO dto = mock(UserDTO.class);
        when(dto.getName()).thenReturn("Jane Doe");
        when(dto.getPhone()).thenReturn("45991341155");
        when(dto.getEmail()).thenReturn("jane.doe@example.com");

        user.update(dto);

        assertEquals("45991341155", user.getPhone());
        assertEquals("Jane Doe", user.getName());
        assertEquals("jane.doe@example.com", user.getEmail());
    }

    @Test
    void testResetPassword() {
        UserBO user = UserBO.builder()
                .withPassword("oldPassword")
                .withName("John Doe")
                .withPhoneNumber("45991341155")
                .withEmail("john.doe@example.com")
                .withRole(EnumRole.CUSTOMER)
                .build();

        user.resetPassword("newPassword123");
        assertNotEquals("newPassword123", user.getPassword());
    }

    @Test
    void testResetPasswordInvalid() {
        UserBO user = UserBO.builder()
                .withName("John Doe")
                .withPhoneNumber("45991341155")
                .withEmail("john.doe@example.com")
                .withRole(EnumRole.CUSTOMER)
                .build();

        Exception exception = assertThrows(AktieException.class, () -> user.resetPassword(""));
        assertEquals(EnumErrorCode.CAMPO_OBRIGATORIO.getKey(), ((AktieException) exception).getErrorCode());

        exception = assertThrows(AktieException.class, () -> user.resetPassword("123"));
        assertEquals(EnumErrorCode.CAMPO_INVALIDO.getKey(), ((AktieException) exception).getErrorCode());
    }

    @Test
    void testHandleDisable() {
        UserBO user = UserBO.builder()
                .withName("John Doe")
                .withPhoneNumber("45991341155")
                .withEmail("john.doe@example.com")
                .withRole(EnumRole.CUSTOMER)
                .build();

        assertNull(user.getDisabledAt());
        user.handleDisable();
        assertNotNull(user.getDisabledAt());
    }

    @Test
    void testValidate() {
        UserBO user = UserBO.builder()
                .withName("John Doe")
                .withPhoneNumber("45991341155")
                .withRole(EnumRole.CUSTOMER)
                .build();

        assertDoesNotThrow(user::validate);
    }

    @Test
    void testValidateThrowsException() {
        assertThrows(AktieException.class, () -> {
            UserBO.builder()
                .withName("John Doe")
                .withPhoneNumber(null)
                .withRole(EnumRole.CUSTOMER)
                .build();
        });
    }
}