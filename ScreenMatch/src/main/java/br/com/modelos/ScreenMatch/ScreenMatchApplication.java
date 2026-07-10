package br.com.modelos.ScreenMatch;

import br.com.modelos.ScreenMatch.Models.DataEpisodeo;
import br.com.modelos.ScreenMatch.Models.DataSerie;
import br.com.modelos.ScreenMatch.Models.DateTemporada;
import br.com.modelos.ScreenMatch.principal.Principal;
import br.com.modelos.ScreenMatch.service.ConsumoAPI;
import br.com.modelos.ScreenMatch.service.ConverteDadosSerie;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.beans.Encoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class ScreenMatchApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ScreenMatchApplication.class, args);

	}

	@Override
	public void run(String... args) throws Exception {
		System.out.println("--- SEJA BEM-VINDO AO SISTEMA DE BUSCA SÉRIE ---");
		Principal.exibirMenu();


//		List<DateTemporada> ListaTemporadas = new ArrayList<>();
//
//		System.out.println(" ");
//		for(int i = 1; i <= serie1.totalTemperodas(); i++){
//			String json2 = ConsumoAPI.ObterDados("http://www.omdbapi.com/?t=Stranger+Things&season="+ i + "&apikey=" + chave);
//			DateTemporada temporada = converte.extrairDados(json2, DateTemporada.class);
//			ListaTemporadas.add(temporada);
//		}
//
//		ListaTemporadas.forEach(System.out::println);
	}
}
