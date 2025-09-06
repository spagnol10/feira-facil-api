package com.aktie.feira.domain.mappers;

import java.util.List;

import com.aktie.feira.domain.dtos.user.PreRegisterUserDTO;
import com.aktie.feira.domain.dtos.user.SimplifiedUserDTO;
import com.aktie.feira.domain.dtos.user.UserCompanyDTO;
import com.aktie.feira.domain.dtos.user.UserDTO;
import com.aktie.feira.domain.entities.UserBO;
import com.aktie.feira.domain.enums.EnumRole;
import com.aktie.feira.domain.utils.ListUtil;
import com.aktie.feira.domain.vo.UuidVO;

/**
 * @author WSpagnol
 */
public class UserMapper {

    public static UserDTO toDTO(UserBO bo) {
        UserDTO dto = new UserDTO();
        List<UserCompanyDTO> companies = null;

        if (ListUtil.isNotNullOrEmpty(bo.getCompanies())) {
            companies = bo.getCompanies().stream()
                    .map(CompanyMapper::toUserCompanyDTO)
                    .toList();

            dto.setCompany(ListUtil.first(companies));
        }

        dto.setId(bo.getId().getValue().toString());
        dto.setName(bo.getName());
        dto.setEmail(bo.getEmail());
        dto.setDocument(bo.getDocument());
        dto.setGender(bo.getGender());
        dto.setPassword(bo.getPassword());
        dto.setActive(bo.active());
        dto.setPhone(bo.getPhone());
        dto.setAddress(AddressMapper.toDTO(bo.getAddress()));
        dto.setBirthdate(bo.getBirthdate());
        dto.setRole(bo.getRole());

        return dto;
    }

    public static UserBO toBO(UserDTO dto) {
        return new UserBO.Builder()
                .withId(new UuidVO(dto.getId()))
                .withName(dto.getName())
                .withEmail(dto.getEmail())
                .withDocument(dto.getDocument())
                .withGender(dto.getGender())
                .withRole(dto.getRole())
                .withPassword(dto.getPassword())
                .withPhoneNumber(dto.getPhone())
                .withAddress(AddressMapper.toBO(dto.getAddress()))
                .withDateOfBirth(dto.getBirthdate())
                .withUpdatedAt(dto.getUpdateAt())
                .build();
    }

    public static UserBO toBO(PreRegisterUserDTO dto) {
        return new UserBO.Builder()
                .withId(new UuidVO(null))
                .withName(dto.getName())
                .withPhoneNumber(dto.getPhone())
                .withRole(dto.getRole())
                .withPassword(dto.getPassword())
                .build();
    }

    public static UserBO toBO(SimplifiedUserDTO dto) {
        return new UserBO.Builder()
                .withId(new UuidVO(null))
                .withName(dto.getName())
                .withEmail(dto.getEmail())
                .withDocument(dto.getDocument())
                .withPhoneNumber(dto.getPhone())
                .withRole(EnumRole.CUSTOMER)
                .build();
    }
}