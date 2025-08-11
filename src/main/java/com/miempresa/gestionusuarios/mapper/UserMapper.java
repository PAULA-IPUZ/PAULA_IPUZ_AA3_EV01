
package com.miempresa.gestionusuarios.mapper;

import com.miempresa.gestionusuarios.dto.UserDTO;
import com.miempresa.gestionusuarios.entity.UserEntity;

/**
 * Mapper simple entre UserEntity y UserDTO.
 * (En proyectos reales, considere MapStruct para mapeo automático)
 */
public class UserMapper {

    public static UserDTO toDTO(UserEntity e) {
        if (e == null) return null;
        return new UserDTO(e.getId(), e.getUsername(), e.getEmail());
    }
}
