package br.com.cefetmg.batalhapokemon.model.normal.pidgey;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Pidgey extends Pokemon {
	public Pidgey(String apelido){
		super(
			apelido,
			"\u001B[30mPidgey\u001B[0m",
			Tipo.NORMAL,
			1,
			40,
			36,
			40,
			56
		);
		//ATAQUES
		adicionarAtaque(new Ataque("Tackle", 40, Tipo.NORMAL));
		adicionarAtaque(new Ataque("Gust", 40, Tipo.NORMAL));
	}



	@Override
	public Pokemon evoluir() {
		return new Pidgeotto(this.getApelido());
	}

	//SOM
	@Override
	public void realizarSom(){
		System.out.println("🔈 Pidgey! Flap-flap!");
	} 
}
