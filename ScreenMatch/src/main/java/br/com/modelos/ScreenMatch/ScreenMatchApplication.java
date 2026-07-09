package br.com.modelos.ScreenMatch;

import br.com.modelos.ScreenMatch.Models.DataEpisodeo;
import br.com.modelos.ScreenMatch.Models.DataSerie;
import br.com.modelos.ScreenMatch.service.ConsumoAPI;
import br.com.modelos.ScreenMatch.service.ConverteDadosSerie;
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
		String chave = System.getenv("APIKEY");
		String json = ConsumoAPI.ObterDados("http://www.omdbapi.com/?t=Stranger+Things&season=1&episode=2&apikey=" + chave);
		ConverteDadosSerie converte = new ConverteDadosSerie();
		DataSerie serie1 = converte.extrairDados(json, DataSerie.class);
		System.out.println(serie1);
		DataEpisodeo dados = converte.extrairDados(json, DataEpisodeo.class);
		System.out.println(dados);

	}
}
