package br.com.cefetmg.batalhapokemon.model.fogo;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Charmeleon extends Pokemon {
    public Charmeleon(String apelido) {
        super(apelido, "Charmeleon", Tipo.FOGO, 2, 58, 64, 58, 80);
        adicionarAtaque(new Ataque("Scratch", 40, Tipo.NORMAL));
        adicionarAtaque(new Ataque("Ember", 40, Tipo.FOGO));
        adicionarAtaque(new Ataque("Fire Fang", 40, Tipo.FOGO));
    }

    @Override
    public Pokemon evoluir() {
        return new Charizard(this.getApelido());
    }

    @Override
    public void realizarSom(){System.out.println("Char! Charmeleon!");}
}
