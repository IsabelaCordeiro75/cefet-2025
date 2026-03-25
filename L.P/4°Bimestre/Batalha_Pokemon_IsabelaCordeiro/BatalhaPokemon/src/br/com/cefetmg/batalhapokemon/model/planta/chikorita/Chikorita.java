package br.com.cefetmg.batalhapokemon.model.planta.chikorita;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Chikorita extends Pokemon {
	public Chikorita(String apelido){
		super(
			apelido,
			"\u001B[32mChikorita\u001B[0m",
			Tipo.PLANTA,
			1,
			45,
			39,
			65,
			45
		);
		//ATAQUES
		adicionarAtaque(new Ataque("Tackle", 40, Tipo.NORMAL));
		adicionarAtaque(new Ataque("Razor Leaf", 55, Tipo.PLANTA));
	}



	@Override
	public Pokemon evoluir() {
		return new Bayleef(this.getApelido());
	}

	//SOM
	@Override
	public void realizarSom(){
		System.out.println("🔈 Chikorita! Chi-ko!");
	} 
}
