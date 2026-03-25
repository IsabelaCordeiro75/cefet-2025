package br.com.cefetmg.batalhapokemon.model.eletrico.pikachu;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Raichu extends Pokemon {
	public Raichu(String apelido){
		super(
			apelido,
			"\u001B[93mRaichu\u001B[0m",
			Tipo.ELETRICO,
			3,
			60,
			72,
			55,
			110
		);
		//Adicionei os ataques do meu pokemon Raichu
		adicionarAtaque(new Ataque("Thunderbolt", 72, Tipo.ELETRICO));
        adicionarAtaque(new Ataque("Thunder", 88, Tipo.ELETRICO));
        adicionarAtaque(new Ataque("Iron Tail", 80, Tipo.NORMAL));
        adicionarAtaque(new Ataque("Quick Attack", 40, Tipo.NORMAL));

	}



	@Override
	public Pokemon evoluir() {
		return this;
	}

	//SOM
	@Override
	public void realizarSom(){
		System.out.println("🔈Rai-Rai-Rai! Raichu!");
	}
}
