package br.com.cefetmg.batalhapokemon.model.fogo.charmander;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Charmeleon extends Pokemon {
	public Charmeleon(String apelido){
		super(
			apelido,
			"\u001B[31mCharmeleon\u001B[0m",
			Tipo.FOGO,
			2,
			58,
			51,
			58,
			80
		);
		//ATAQUES
		adicionarAtaque(new Ataque("Flame Tail", 60, Tipo.FOGO));
		adicionarAtaque(new Ataque("Fire Fang", 65, Tipo.FOGO));
		adicionarAtaque(new Ataque("Slash", 70, Tipo.NORMAL));
	}



	@Override
	public Pokemon evoluir() {
		return new Charizard(this.getApelido());
	}

	//SOM
	@Override
	public void realizarSom(){
		System.out.println("🔈 Charmeleon! Grrr... blaze!");
	} 
}
