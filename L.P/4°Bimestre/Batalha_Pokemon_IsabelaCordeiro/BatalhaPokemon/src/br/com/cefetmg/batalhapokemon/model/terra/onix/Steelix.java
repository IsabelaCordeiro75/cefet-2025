package br.com.cefetmg.batalhapokemon.model.terra.onix;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Steelix extends Pokemon {
	public Steelix(String apelido){
		super(
			apelido,
			"\u001B[95mSteelix\u001B[0m",
			Tipo.TERRA,
			2,
			75,
			68,
			200,
			30
		);
		//ATAQUES
		adicionarAtaque(new Ataque("Iron Tail", 80, Tipo.NORMAL));
		adicionarAtaque(new Ataque("Dig", 80, Tipo.TERRA));
	}



	@Override
	public Pokemon evoluir() {
		return this;
	}

	//SOM
	@Override
	public void realizarSom(){
		System.out.println("🔈 Steelix! Clank-clank!");
	} 
}
