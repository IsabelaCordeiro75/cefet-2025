package br.com.cefetmg.batalhapokemon.model.normal.pidgey;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Pidgeot extends Pokemon {
	public Pidgeot(String apelido){
		super(
			apelido,
			"\u001B[30mPidgeot\u001B[0m",
			Tipo.NORMAL,
			3,
			83,
			64,
			75,
			101
		);
		//ATAQUES
		adicionarAtaque(new Ataque("Hurricane", 88, Tipo.NORMAL));
		adicionarAtaque(new Ataque("Wing Attack", 60, Tipo.NORMAL));
	}



	@Override
	public Pokemon evoluir() {
		return this;
	}

	//SOM
	@Override
	public void realizarSom(){
		System.out.println("🔈 Pidgeot!");
	} 
}
