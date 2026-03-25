package br.com.cefetmg.batalhapokemon.model.normal.meowth;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Meowth extends Pokemon {
	public Meowth(String apelido){
		super(
			apelido,
			"\u001B[30mMeowth\u001B[0m",
			Tipo.NORMAL,
			1,
			40,
			36,
			35,
			90
		);
		//ATAQUES
		adicionarAtaque(new Ataque("Scratch", 40, Tipo.NORMAL));
		adicionarAtaque(new Ataque("Pay Day", 40, Tipo.NORMAL));
	}



	@Override
	public Pokemon evoluir() {
		return new Persian(this.getApelido());
	}

	//SOM
	@Override
	public void realizarSom(){
		System.out.println("🔈 Meowth! Meow-meow!");
	} 
}
