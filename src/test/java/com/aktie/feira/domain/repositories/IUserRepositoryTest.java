package com.aktie.feira.domain.repositories;

import com.aktie.feira.domain.entities.UserBO;
import com.aktie.feira.domain.enums.EnumGender;
import com.aktie.feira.domain.enums.EnumRole;
import com.aktie.feira.domain.vo.QueryFieldInfoVO;
import com.aktie.feira.domain.vo.UuidVO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class IUserRepositoryTest {

    private IUserRepository userRepository;
    private UserBO userBO;

    @BeforeEach
    void setUp() {
        userBO = new UserBO.Builder()
                .withId(new UuidVO("123e4567-e89b-12d3-a456-426614174000"))
                .withName("John Doe")
                .withEmail("john.doe@example.com")
                .withDocument("123456789")
                .withGender(EnumGender.MALE)
                .withRole(EnumRole.CUSTOMER)
                .withPassword("password123")
                .withPhoneNumber("1234567890")
                .build();

        userRepository = Mockito.mock(IUserRepository.class);
    }

    @Test
    void testCreate() {
        when(userRepository.create(userBO)).thenReturn(userBO);

        UserBO createdUser = userRepository.create(userBO);

        assertNotNull(createdUser);
        assertEquals("John Doe", createdUser.getName());
        verify(userRepository, times(1)).create(userBO);
    }

    @Test
    void testFindFirstBy() {
        QueryFieldInfoVO queryField = new QueryFieldInfoVO("email", "john.doe@example.com");
        when(userRepository.findFirstBy(Collections.singletonList(queryField))).thenReturn(userBO);

        UserBO foundUser = userRepository.findFirstBy(Collections.singletonList(queryField));

        assertNotNull(foundUser);
        assertEquals("John Doe", foundUser.getName());
        verify(userRepository, times(1)).findFirstBy(anyList());
    }

    @Test
    void testMerge() {
        when(userRepository.merge(userBO)).thenReturn(userBO);

        UserBO mergedUser = userRepository.merge(userBO);

        assertNotNull(mergedUser);
        assertEquals("John Doe", mergedUser.getName());
        verify(userRepository, times(1)).merge(userBO);
    }

    @Test
    void testFindAllBy() {
        QueryFieldInfoVO queryField = new QueryFieldInfoVO("role", "CUSTOMER");
        when(userRepository.findAllBy(Collections.singletonList(queryField))).thenReturn(List.of(userBO));

        List<UserBO> users = userRepository.findAllBy(Collections.singletonList(queryField));

        assertNotNull(users);
        assertEquals(1, users.size());
        assertEquals("John Doe", users.get(0).getName());
        verify(userRepository, times(1)).findAllBy(anyList());
    }
}