package com.SystemAuthentication.Sistema.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="Usuario")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id_Usuario")
    private Long Id_Usuario;

    @Column(name = "nombre_U") //No es necesario el @Column
    private String nombre_U;
    @Column(name = "email_U")
    private String email_U;
    @Column(name = "password_U")
    private String password_U;
    @Column(name = "rol_U")
    private int rol_U;

    @Override
    public String toString(){
        return "Usuarios{" +
        "id: " + Id_Usuario +
                ", NombreUsuario: '" + nombre_U + '\'' +
                ", Email: " + email_U +
                ", Contrasenia: " + password_U +
                ", Rol: " + rol_U +
                '}';
    }
}
