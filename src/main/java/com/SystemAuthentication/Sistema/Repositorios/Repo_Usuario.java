package com.SystemAuthentication.Sistema.Repositorios;

import com.SystemAuthentication.Sistema.Entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface Repo_Usuario extends JpaRepository<Usuario,Long> {
}
