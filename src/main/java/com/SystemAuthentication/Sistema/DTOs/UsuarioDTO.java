package com.SystemAuthentication.Sistema.DTOs;

public class UsuarioDTO {
    private Long Id_Usuario;
    private String nombre_U;
    private String email_U;
    private String password_U;
    private int rol_U;

    public UsuarioDTO(Long id_Usuario, String nombre_U, String email_U, String password_U, int rol_U) {
        this.Id_Usuario = id_Usuario;
        this.nombre_U = nombre_U;
        this.email_U = email_U;
        this.password_U = password_U;
        this.rol_U = rol_U;
    }

    public Long getId_Usuario() {
        return Id_Usuario;
    }

    public void setId_Usuario(Long id_Usuario) {
        Id_Usuario = id_Usuario;
    }

    public String getNombre_U() {
        return nombre_U;
    }

    public void setNombre_U(String nombre_U) {
        this.nombre_U = nombre_U;
    }

    public String getEmail_U() {
        return email_U;
    }

    public void setEmail_U(String email_U) {
        this.email_U = email_U;
    }

    public String getPassword_U() {
        return password_U;
    }

    public void setPassword_U(String password_U) {
        this.password_U = password_U;
    }

    public int getRol_U() {
        return rol_U;
    }

    public void setRol_U(int rol_U) {
        this.rol_U = rol_U;
    }

    @Override
    public String toString() {
        return "UsuarioDTO{" +
                "Id_Usuario=" + Id_Usuario +
                ", nombre_U='" + nombre_U + '\'' +
                ", email_U='" + email_U + '\'' +
                ", password_U='" + password_U + '\'' +
                ", rol_U=" + rol_U +
                '}';
    }
}
