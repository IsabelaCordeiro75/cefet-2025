package br.com.cefetmg.batalhapokemon.model.normal.meowth;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Persian extends Pokemon {
	public Persian(String apelido){
		super(
			apelido,
			"\u001B[30mPersian\u001B[0m",
			Tipo.NORMAL,
			2,
			65,
			56,
			60,
			115
		);
		//ATAQUES
		adicionarAtaque(new Ataque("Slash", 70, Tipo.NORMAL));
		adicionarAtaque(new Ataque("Bite", 60, Tipo.NORMAL));
	}



	@Override
	public Pokemon evoluir() {
		return this;
	}

	//SOM
	@Override
	public void realizarSom(){
		System.out.println("🔈 Persian... purrr~ elegant!");
	} 
}
