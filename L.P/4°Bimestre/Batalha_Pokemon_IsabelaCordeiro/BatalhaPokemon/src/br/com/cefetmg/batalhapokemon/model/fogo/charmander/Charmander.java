package br.com.cefetmg.batalhapokemon.model.fogo.charmander;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Charmander extends Pokemon {
	public Charmander(String apelido){
		super(
			apelido,
			"\u001B[31mCharmander\u001B[0m",
			Tipo.FOGO,
			1,
			39,
			42,
			43,
			65
		);
		//ATAQUES
		adicionarAtaque(new Ataque("Scratch", 40, Tipo.NORMAL));
		adicionarAtaque(new Ataque("Ember", 40, Tipo.FOGO));
	}



	@Override
	public Pokemon evoluir() {
		return new Charmeleon(this.getApelido());
	}

	//SOM
	@Override
	public void realizarSom(){
		System.out.println("🔈 Charmander! Char-char! 🔥");
	} 
}
