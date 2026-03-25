package br.com.cefetmg.batalhapokemon.model.terra.sandshrew;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Sandslash extends Pokemon {
	public Sandslash(String apelido){
		super(
			apelido,
			"\u001B[95mSandslash\u001B[0m",
			Tipo.TERRA,
			2,
			75,
			80,
			110,
			65
		);
		//ATAQUES
		adicionarAtaque(new Ataque("Earthquake", 80, Tipo.TERRA));
		adicionarAtaque(new Ataque("Slash", 70, Tipo.NORMAL));
	}



	@Override
	public Pokemon evoluir() {
		return this;
	}

	//SOM
	@Override
	public void realizarSom(){
		System.out.println("🔈 Sandslash! Slash!");
	} 
}
