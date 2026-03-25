package br.com.cefetmg.batalhapokemon.model.eletrico.pikachu;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Pikachu extends Pokemon {
	public Pikachu(String apelido){
		super(
			apelido,
			"\u001B[93mPikachu\u001B[0m",
			Tipo.ELETRICO,
			2,
			35,
			44,
			40,
			90
		);
		////Adicionei os ataques do meu pokemon
        adicionarAtaque(new Ataque("Thunder Shock", 40, Tipo.ELETRICO));
        adicionarAtaque(new Ataque("Thunderbolt", 72, Tipo.ELETRICO));
        adicionarAtaque(new Ataque("Quick Attack", 40, Tipo.NORMAL));

	}



	@Override
	public Pokemon evoluir() {
		return new Raichu(this.getApelido());
	}

	//SOM
	@Override
	public void realizarSom(){
		System.out.println("🔈Pikachu! Pika-Pika");
	}
}
