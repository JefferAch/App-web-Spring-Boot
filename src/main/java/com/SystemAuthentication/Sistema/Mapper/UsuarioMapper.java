package com.SystemAuthentication.Sistema.Mapper;

import com.SystemAuthentication.Sistema.DTOs.UsuarioDTO;
import com.SystemAuthentication.Sistema.Entity.Usuario;

public class UsuarioMapper {
    public static UsuarioDTO toDTO(Usuario usuario){
        return new UsuarioDTO(usuario.getId_Usuario(), usuario.getNombre_U(), usuario.getEmail_U(), usuario.getPassword_U(), usuario.getRol_U());
    }

    public static Usuario toEntity(UsuarioDTO dto){
        Usuario usuario = new Usuario();
        usuario.setId_Usuario(dto.getId_Usuario());
        usuario.setNombre_U(dto.getNombre_U());
        usuario.setEmail_U(dto.getEmail_U());
        usuario.setPassword_U(dto.getPassword_U());
        usuario.setRol_U(dto.getRol_U());
        return usuario;
    }
}
