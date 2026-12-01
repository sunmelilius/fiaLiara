package com.senai.fia;

import com.senai.fia.entity.Carro;
import com.senai.fia.entity.Piloto;
import com.senai.fia.entity.TempoDeVolta;
import com.senai.fia.repository.CarroRepository;
import com.senai.fia.repository.TempoDeVoltaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.senai.fia.repository.PilotoRepository;

import java.sql.Timestamp;
import java.util.List;

@SpringBootApplication
public class FiaApplication implements CommandLineRunner {

	@Autowired
	PilotoRepository pilotoRepository;
	@Autowired
	CarroRepository carroRepository;
	@Autowired
	TempoDeVoltaRepository tempoDeVoltaRepository;

	public static void main(String[] args) {
		SpringApplication.run(FiaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Piloto piloto = new Piloto();
		piloto.setNome("Liara");
		piloto.setCarteira("Fia 2026");
		piloto.setNumero(2);
		piloto.setPontuacao(0.0);
		piloto.setIdade(17);

		pilotoRepository.save(piloto);
		List<Piloto> pilotos = pilotoRepository.findAll();

		for (Piloto p : pilotos) {
			System.out.println(p);
		}

		Carro carro = new Carro();
		carro.setModelo("Duster");
		carro.setMarca("Renault");
		carro.setAno(2015);
		carro.setPeso(1.250);
		carro.setWhp(115);
		carro.setIdentficador("ABC1234");

		carroRepository.save(carro);
		List<Carro> carros = carroRepository.findAll();

		for (Carro c : carros) {
			System.out.println(c);
		}

		TempoDeVolta tempo_de_volta = new TempoDeVolta();

		tempo_de_volta.setTempo(new Timestamp(System.currentTimeMillis()));
		tempo_de_volta.setPiloto(piloto);
		tempo_de_volta.setCarro(carro);

		tempoDeVoltaRepository.save(tempo_de_volta);

		List<TempoDeVolta> tempoDeVoltas = tempoDeVoltaRepository.findAll();


		for (TempoDeVolta t : tempoDeVoltas) {
			System.out.println(t);


			List<Piloto> pilotos = pilotoRepository.findAll();


			for (Piloto p : pilotos) {
				System.out.println(p);


				List<Carro> carros = carroRepository.findAll();


				for (Carro c : carros) {
					System.out.println(c);
				}
			}
		}
	}
}
