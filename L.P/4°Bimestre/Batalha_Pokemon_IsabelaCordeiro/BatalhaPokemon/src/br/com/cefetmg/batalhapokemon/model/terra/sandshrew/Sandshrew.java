package br.com.cefetmg.batalhapokemon.model.terra.sandshrew;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Sandshrew extends Pokemon {
	public Sandshrew(String apelido){
		super(
			apelido,
			"\u001B[95mSandshrew\u001B[0m",
			Tipo.TERRA,
			1,
			50,
			60,
			85,
			40
		);
		//ATAQUES
		adicionarAtaque(new Ataque("Scratch", 40, Tipo.NORMAL));
		adicionarAtaque(new Ataque("Sand Attack", 40, Tipo.TERRA));
	}



	@Override
	public Pokemon evoluir() {
		return new Sandslash(this.getApelido());
	}

	//SOM
	@Override
	public void realizarSom(){
		System.out.println("🔈 Sandshrew! Sss-ss!");
	} 
}
