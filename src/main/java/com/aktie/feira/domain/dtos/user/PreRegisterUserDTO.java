package com.aktie.feira.domain.dtos.user;

import com.aktie.feira.domain.enums.EnumRole;

/**
 * @author WSpagnol
 */
public class PreRegisterUserDTO {

    private String name;

    private String phone;

    private EnumRole role;

    private String password;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public EnumRole getRole() {
        return role;
    }

    public void setRole(EnumRole role) {
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}