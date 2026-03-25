package br.com.cefetmg.batalhapokemon.model.planta.chikorita;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Bayleef extends Pokemon {
	public Bayleef(String apelido){
		super(
			apelido,
			"\u001B[32mBayleef\u001B[0m",
			Tipo.PLANTA,
			2,
			60,
			50,
			80,
			60
		);
		//ATAQUES
		adicionarAtaque(new Ataque("Razor Leaf", 55, Tipo.PLANTA));
		adicionarAtaque(new Ataque("Synthesis", 0, Tipo.PLANTA));
	}



	@Override
	public Pokemon evoluir() {
		return new Meganium(this.getApelido());
	}

	//SOM
	@Override
	public void realizarSom(){
		System.out.println("🔈 Bayleef! Leaf rustle!");
	} 
}
