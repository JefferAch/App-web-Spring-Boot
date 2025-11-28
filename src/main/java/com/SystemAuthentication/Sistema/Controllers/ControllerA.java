package com.SystemAuthentication.Sistema.Controllers;

import com.SystemAuthentication.Sistema.DTOs.UsuarioDTO;
import com.SystemAuthentication.Sistema.Services.UsuarioServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/usuarios")
public class ControllerA {

    @Autowired
    private UsuarioServices usuarioServices;

    @GetMapping
    public List<UsuarioDTO> consulta(){
        return usuarioServices.consulta();
    }

    @GetMapping("/{id}")
    public UsuarioDTO buscarPorId(@PathVariable Long id){
        return usuarioServices.buscarId(id);
    }

    @PostMapping
    public UsuarioDTO insertarUsuario(@RequestBody UsuarioDTO usuarioDTO){
        return usuarioServices.ingresarUsuario(usuarioDTO);
    }

    @PutMapping("/{id}")
    public UsuarioDTO actualizarUsuario(@PathVariable Long id, @RequestBody UsuarioDTO usuarioDTO){
        return usuarioServices.actualizarUsuario(id, usuarioDTO);
    }

    @DeleteMapping("/{id}")
    public String eliminarUsuario(@PathVariable Long id){
        return usuarioServices.eliminarUsuario(id);
    }

}
