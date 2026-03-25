package br.com.cefetmg.batalhapokemon.model.planta.gloom;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Vileplume extends Pokemon {
	public Vileplume(String apelido){
		super(
			apelido,
			"\u001B[32mVileplume\u001B[0m",
			Tipo.PLANTA,
			3,
			75,
			64,
			85,
			50
		);
		//ATAQUES
		adicionarAtaque(new Ataque("Petal Dance", 96, Tipo.PLANTA));
		adicionarAtaque(new Ataque("Solar Beam", 96, Tipo.PLANTA));
	}



	@Override
	public Pokemon evoluir() {
		return this;
	}

	//SOM
	@Override
	public void realizarSom(){
		System.out.println("🔈 Vileplume! Floral blast!");
	}
}
