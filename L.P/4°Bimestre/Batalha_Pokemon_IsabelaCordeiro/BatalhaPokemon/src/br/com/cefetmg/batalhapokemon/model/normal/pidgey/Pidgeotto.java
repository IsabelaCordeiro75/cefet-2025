package br.com.cefetmg.batalhapokemon.model.normal.pidgey;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Pidgeotto extends Pokemon {
	public Pidgeotto(String apelido){
		super(
			apelido,
			"\u001B[30mPidgeotto\u001B[0m",
			Tipo.NORMAL,
			2,
			63,
			48,
			55,
			71
		);
		//ATAQUES
		adicionarAtaque(new Ataque("Wing Attack", 60, Tipo.NORMAL));
		adicionarAtaque(new Ataque("Quick Attack", 40, Tipo.NORMAL));
	}



	@Override
	public Pokemon evoluir() {
		return new Pidgeot(this.getApelido());
	}

	//SOM
	@Override
	public void realizarSom(){
		System.out.println("🔈Pidgeotto! Whoosh!");
	} 
}
