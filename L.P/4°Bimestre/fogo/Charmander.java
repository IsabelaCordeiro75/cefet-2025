package br.com.cefetmg.batalhapokemon.model.fogo;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Charmander extends Pokemon {
    public Charmander(String apelido) {
        super(apelido, "Charmander", Tipo.FOGO, 1, 50, 16, 10, 80);
        adicionarAtaque(new Ataque("Scratch", 40, Tipo.NORMAL));
        adicionarAtaque(new Ataque("Ember", 40, Tipo.FOGO));
    }

    @Override
    public Pokemon evoluir() {
        return new Charmeleon(this.getApelido());
    }

    @Override
    public void realizarSom(){System.out.println("Char! Charmander!");}
}
