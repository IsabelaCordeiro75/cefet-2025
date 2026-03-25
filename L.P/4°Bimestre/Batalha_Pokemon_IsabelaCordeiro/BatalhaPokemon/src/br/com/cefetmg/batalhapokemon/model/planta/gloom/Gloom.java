package br.com.cefetmg.batalhapokemon.model.planta.gloom;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Gloom extends Pokemon {
	public Gloom(String apelido){
		super(
			apelido,
			"\u001B[32mGloom\u001B[0m",
			Tipo.PLANTA,
			2,
			60,
			52,
			70,
			40
		);
		//ATAQUES
		adicionarAtaque(new Ataque("Acid", 40, Tipo.PLANTA));
		adicionarAtaque(new Ataque("Poison Powder", 0, Tipo.PLANTA));
	}



	@Override
	public Pokemon evoluir() {
		return new Vileplume(this.getApelido());
	}

	//SOM
	@Override
	public void realizarSom(){
		System.out.println("🔈 Gloom... zzzzz...");
	}
}
