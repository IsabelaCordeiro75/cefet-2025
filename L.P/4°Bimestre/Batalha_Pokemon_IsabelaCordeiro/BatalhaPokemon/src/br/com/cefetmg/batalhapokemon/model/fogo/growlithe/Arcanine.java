package br.com.cefetmg.batalhapokemon.model.fogo.growlithe;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Arcanine extends Pokemon {
	public Arcanine(String apelido){
		super(
			apelido,
			"\u001B[31mArcanine\u001B[0m",
			Tipo.FOGO,
			2,
			90,
			88,
			80,
			95
		);
		//ATAQUES
		adicionarAtaque(new Ataque("Flare Blitz", 96, Tipo.FOGO));
		adicionarAtaque(new Ataque("Extreme Speed", 80, Tipo.NORMAL));
		adicionarAtaque(new Ataque("Bite", 60, Tipo.NORMAL));
	}



	@Override
	public Pokemon evoluir() {
		return this;
	}

	//SOM
	@Override
	public void realizarSom(){
		System.out.println("🔈 Arcanine! Majestic howl!");
	} 
}
