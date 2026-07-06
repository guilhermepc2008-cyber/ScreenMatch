package br.com.modelos.ScreenMatch;

import br.com.modelos.ScreenMatch.service.ConsumoAPI;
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
		System.out.println("oi");
		ConsumoAPI.ObterDados("https://www.omdbapi.com/?t=divertidamente2&apikey=a08dd756");
	}
}
