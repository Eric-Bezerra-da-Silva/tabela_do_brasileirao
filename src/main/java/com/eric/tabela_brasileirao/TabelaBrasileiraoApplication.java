package com.eric.tabela_brasileirao.model.Times;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;

@SpringBootApplication
public class TabelaBrasileiraoApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(TabelaBrasileiraoApplication.class, args);
	}
	@Override
	public void run(String... args) throws Exception {

				Times flamengo = new Times(1, "flamengo");
				Times palmeiras = new Times(2, "palmeiras");

				flamengo.registrarVitoria();
				flamengo.registrarGolsMarcados(3);
				flamengo.registrarGolsSofridos(1);

				palmeiras.registrarDerrota();
				palmeiras.registrarGolsMarcados(1);
				palmeiras.registrarGolsSofridos(3);

				flamengo.exibirStatus();
				palmeiras.exibirStatus();
			}
		}



