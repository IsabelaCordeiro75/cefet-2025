package br.com.cefetmg.batalhapokemon.model.terra.onix;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Onix extends Pokemon {
	public Onix(String apelido){
		super(
			apelido,
			"\u001B[95mOnix\u001B[0m",
			Tipo.TERRA,
			1,
			35,
			36,
			160,
			70
		);
		//ATAQUES
		adicionarAtaque(new Ataque("Rock Throw", 50, Tipo.TERRA));
		adicionarAtaque(new Ataque("Tackle", 40, Tipo.NORMAL));
	}



	@Override
	public Pokemon evoluir() {
		return new Steelix(this.getApelido());
	}

	//SOM
	@Override
	public void realizarSom(){
		System.out.println("🔈 Onix! Rumble!");
	} 
}
