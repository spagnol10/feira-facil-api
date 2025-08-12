package com.aktie.feira.domain.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EnumRoleTest {

    @Test
    void testGetKey() {
        assertEquals("CUSTOMER", EnumRole.CUSTOMER.getKey());
        assertEquals("ADMIN", EnumRole.ADMIN.getKey());
        assertEquals("SELLER", EnumRole.SELLER.getKey());
    }

    @Test
    void testGetDescription() {
        assertEquals("Cliente", EnumRole.CUSTOMER.getDescription());
        assertEquals("Administrador", EnumRole.ADMIN.getDescription());
        assertEquals("Vendedor", EnumRole.SELLER.getDescription());
    }

    @Test
    void testContainsInEnum() {
        assertTrue(EnumRole.CUSTOMER.containsInEnum("CUSTOMER"));
        assertFalse(EnumRole.CUSTOMER.containsInEnum("INVALID_KEY"));
    }

    @Test
    void testParseByKey() {
        assertEquals(EnumRole.CUSTOMER, EnumRole.parseByKey("CUSTOMER"));
        assertEquals(EnumRole.ADMIN, EnumRole.parseByKey("ADMIN"));
        assertEquals(EnumRole.SELLER, EnumRole.parseByKey("SELLER"));
        assertNull(EnumRole.parseByKey("INVALID_KEY"));
    }
}