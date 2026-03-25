package br.com.cefetmg.batalhapokemon.model.eletrico.luxio;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Luxray extends Pokemon {
	public Luxray(String apelido){
		super(
			apelido,
			"\u001B[93mLuxray\u001B[0m",
			Tipo.ELETRICO,
			3,
			80,
			96,
			79,
			70
		);
		////Adicionei os ataques do meu pokemon
        adicionarAtaque(new Ataque("Crunch", 80, Tipo.NORMAL));
        adicionarAtaque(new Ataque("Thunderbolt", 72, Tipo.ELETRICO));
        adicionarAtaque(new Ataque("Wild Charge", 72, Tipo.ELETRICO));

	}


	@Override
	public Pokemon evoluir() {
		return this;
	}
	//SOM
	@Override
	public void realizarSom(){
		System.out.println("⚡ Luxray! Spark-blast!");
	} 
}
