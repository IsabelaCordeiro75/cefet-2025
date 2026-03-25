package br.com.cefetmg.batalhapokemon.model.fogo.charmander;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Charizard extends Pokemon {
	public Charizard(String apelido){
		super(
			apelido,
			"\u001B[31mCharizard\u001B[0m",
			Tipo.FOGO,
			3,
			78,
			67,
			78,
			100
		);
		//ATAQUES
		adicionarAtaque(new Ataque("Flamethrower", 72, Tipo.FOGO));
		adicionarAtaque(new Ataque("Wing Attack", 60, Tipo.NORMAL));
		adicionarAtaque(new Ataque("Fire Spin", 35, Tipo.FOGO));
	}



	@Override
	public Pokemon evoluir() {
		return this;
	}

	//SOM
	@Override
	public void realizarSom(){
		System.out.println("🔈 Charizard! ROAR!!! 🔥");
	} 
}
