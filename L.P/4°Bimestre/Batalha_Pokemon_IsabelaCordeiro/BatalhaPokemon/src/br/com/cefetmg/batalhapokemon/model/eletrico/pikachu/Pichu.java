package br.com.cefetmg.batalhapokemon.model.eletrico.pikachu;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Pichu extends Pokemon {
	public Pichu(String apelido){
		super(
			apelido,
			"\u001B[93mPichu\u001B[0m",
			Tipo.ELETRICO,
			1,
			20,
			32,
			15,
			60
		);
		////Adicionei os ataques do meu pokemon
        adicionarAtaque(new Ataque("Quick Attack", 40, Tipo.NORMAL));
		adicionarAtaque(new Ataque("Thunder Shock", 40, Tipo.ELETRICO));


	}



	@Override
	public Pokemon evoluir() {
		return new Pikachu(this.getApelido());
	}

	//SOM
	@Override
	public void realizarSom(){
		System.out.println("🔈Pichu! Pich-Pichuu!");
	}
}
