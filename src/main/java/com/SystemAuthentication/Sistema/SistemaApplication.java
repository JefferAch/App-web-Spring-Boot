package com.SystemAuthentication.Sistema;

import com.SystemAuthentication.Sistema.Entity.Usuario;
import com.SystemAuthentication.Sistema.Repositorios.Repo_Usuario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.util.List;

@SpringBootApplication
@EnableJpaRepositories("com.SystemAuthentication.Sistema.Repositorios")
@EntityScan("com.SystemAuthentication.Sistema.Entity")
public class SistemaApplication implements CommandLineRunner {

    @Autowired
    private Repo_Usuario repoUsuario;

	public static void main(String[] args) {
		SpringApplication.run(SistemaApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Aplicacion inicializada correctamente");
        List<Usuario> usuarios = repoUsuario.findAll();
        usuarios.stream().forEach(System.out::println);
    }
}
