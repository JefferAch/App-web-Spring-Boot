
package com.SystemAuthentication.Sistema.Services;

import com.SystemAuthentication.Sistema.DTOs.UsuarioDTO;
import com.SystemAuthentication.Sistema.Entity.Usuario;
import com.SystemAuthentication.Sistema.Mapper.UsuarioMapper;
import com.SystemAuthentication.Sistema.Repositorios.Repo_Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UsuarioServices {

    @Autowired
    private Repo_Usuario repoUsuario;


    public List<UsuarioDTO> consulta(){
        return repoUsuario.findAll().stream().map(UsuarioMapper::toDTO).collect(Collectors.toList());
    }

    public UsuarioDTO buscarId(Long id){
        Usuario usuario = repoUsuario.findById(id).orElseThrow(()-> new RuntimeException("Usuario con id: " + id + " no encontrado"));
        return UsuarioMapper.toDTO(usuario);
    }

    public UsuarioDTO ingresarUsuario(UsuarioDTO DTO_U){
        Usuario usuario = UsuarioMapper.toEntity(DTO_U);
        Usuario ingresado = repoUsuario.save(usuario);
        return UsuarioMapper.toDTO(ingresado);
    }

    public UsuarioDTO actualizarUsuario(Long id, UsuarioDTO dto){
        Optional<Usuario> existe = repoUsuario.findById(id);

        if(existe.isPresent()){
            Usuario usuario = existe.get();
            usuario.setNombre_U(dto.getNombre_U());
            usuario.setEmail_U(dto.getEmail_U());
            usuario.setPassword_U(dto.getPassword_U());
            usuario.setRol_U(dto.getRol_U());

            Usuario actualizado = repoUsuario.save(usuario);

            return UsuarioMapper.toDTO(actualizado);
        }
        else{
            throw new RuntimeException("Usuario no encontrado con el id: " + id);
        }
    }

    public String eliminarUsuario(Long id){
        if(repoUsuario.existsById(id)){
            repoUsuario.deleteById(id);
            return "Articulo eliminado correctamente";
        }
        else {
            return "No se ha encontrado el Id: " + id;
        }
    }
}