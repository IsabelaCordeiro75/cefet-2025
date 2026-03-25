package br.com.cefetmg.batalhapokemon.model.fogo.growlithe;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Growlithe extends Pokemon {
	public Growlithe(String apelido){
		super(
			apelido,
			"\u001B[31mGrowlithe\u001B[0m",
			Tipo.FOGO,
			1,
			55,
			56,
			45,
			60
		);
		//ATAQUES
		adicionarAtaque(new Ataque("Bite", 60, Tipo.NORMAL));
		adicionarAtaque(new Ataque("Ember", 40, Tipo.FOGO));
	}



	@Override
	public Pokemon evoluir() {
		return new Arcanine(this.getApelido());
	}

	//SOM
	@Override
	public void realizarSom(){
		System.out.println("🔈 Growlithe! Arf-woof!");
	} 
}
