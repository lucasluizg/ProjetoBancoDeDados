package ads.bcd.ProjetoBCDPokemon;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ProjetoBcdPokemonApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProjetoBcdPokemonApplication.class, args);
	}

	@Bean
	// Injetamos o componente de lógica (TesteComponent) e o chamamos.
	// Este arquivo NÃO TEM @Transactional.
	public CommandLineRunner mexerComDados(TesteComponent testeComponent) {
		return args -> {
			testeComponent.rodarTestes(); // Chama o método transacional no outro arquivo
		};
	}

}
