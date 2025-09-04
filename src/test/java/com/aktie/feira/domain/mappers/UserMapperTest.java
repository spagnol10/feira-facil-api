package com.aktie.feira.domain.mappers;

import com.aktie.feira.domain.dtos.user.PreRegisterUserDTO;
import com.aktie.feira.domain.dtos.user.SimplifiedUserDTO;
import com.aktie.feira.domain.dtos.user.UserDTO;
import com.aktie.feira.domain.entities.UserBO;
import com.aktie.feira.domain.enums.EnumGender;
import com.aktie.feira.domain.enums.EnumRole;
import com.aktie.feira.domain.vo.UuidVO;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserMapperTest {

    @Test
    void testToDTO() {
        UserBO userBO = new UserBO.Builder()
                .withId(new UuidVO("123e4567-e89b-12d3-a456-426614174000"))
                .withName("John Doe")
                .withEmail("john.doe@example.com")
                .withDocument("123456789")
                .withGender(EnumGender.MALE)
                .withRole(EnumRole.CUSTOMER)
                .withPassword("password123")
                .withPhoneNumber("45991341155")
                .build();

        UserDTO userDTO = UserMapper.toDTO(userBO);

        assertEquals("123e4567-e89b-12d3-a456-426614174000", userDTO.getId());
        assertEquals("John Doe", userDTO.getName());
        assertEquals("john.doe@example.com", userDTO.getEmail());
        assertEquals("123456789", userDTO.getDocument());
        assertEquals("MALE", userDTO.getGender().getKey());
        assertEquals(EnumRole.CUSTOMER, userDTO.getRole());
        assertEquals("password123", userDTO.getPassword());
        assertEquals("45991341155", userDTO.getPhone());
    }

    @Test
    void testToBOFromUserDTO() {
        UserDTO userDTO = new UserDTO();
        userDTO.setId("123e4567-e89b-12d3-a456-426614174000");
        userDTO.setName("John Doe");
        userDTO.setEmail("john.doe@example.com");
        userDTO.setDocument("123456789");
        userDTO.setGender(EnumGender.MALE);
        userDTO.setRole(EnumRole.CUSTOMER);
        userDTO.setPassword("password123");
        userDTO.setPhone("45991341155");

        UserBO userBO = UserMapper.toBO(userDTO);

        assertEquals("123e4567-e89b-12d3-a456-426614174000", userBO.getId().getValue().toString());
        assertEquals("John Doe", userBO.getName());
        assertEquals("john.doe@example.com", userBO.getEmail());
        assertEquals("123456789", userBO.getDocument());
        assertEquals("MALE", userDTO.getGender().getKey());
        assertEquals(EnumRole.CUSTOMER, userBO.getRole());
        assertEquals("password123", userBO.getPassword());
        assertEquals("45991341155", userBO.getPhone());
    }

    @Test
    void testToBOFromPreRegisterUserDTO() {
        PreRegisterUserDTO preRegisterUserDTO = new PreRegisterUserDTO();
        preRegisterUserDTO.setName("John Doe");
        preRegisterUserDTO.setPhone("45991341155");
        preRegisterUserDTO.setRole(EnumRole.CUSTOMER);
        preRegisterUserDTO.setPassword("password123");

        UserBO userBO = UserMapper.toBO(preRegisterUserDTO);

        assertNotNull(userBO.getId().getValue());
        assertEquals("John Doe", userBO.getName());
        assertEquals("45991341155", userBO.getPhone());
        assertEquals(EnumRole.CUSTOMER, userBO.getRole());
        assertEquals("password123", userBO.getPassword());
    }

    @Test
    void testToBOFromSimplifiedUserDTO() {
        SimplifiedUserDTO simplifiedUserDTO = new SimplifiedUserDTO();
        
        simplifiedUserDTO.setName("John Doe");
        simplifiedUserDTO.setEmail("john.doe@example.com");
        simplifiedUserDTO.setDocument("123456789");
        simplifiedUserDTO.setPhone("45991341155");

        UserBO userBO = UserMapper.toBO(simplifiedUserDTO);

        assertNotNull(userBO.getId().getValue());
        assertEquals("John Doe", userBO.getName());
        assertEquals("john.doe@example.com", userBO.getEmail());
        assertEquals("123456789", userBO.getDocument());
        assertEquals("45991341155", userBO.getPhone());
        assertEquals(EnumRole.CUSTOMER, userBO.getRole());
    }
}