package br.com.modelos.ScreenMatch;

import br.com.modelos.ScreenMatch.principal.Principal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreenMatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenMatchApplication.class, args);

	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("--- SEJA BEM-VINDO AO SISTEMA DE BUSCA SÉRIE ---");
		Principal.exibirMenu();


	}
}
