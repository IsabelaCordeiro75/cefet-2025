package br.com.cefetmg.batalhapokemon.model.fogo;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Charizard extends Pokemon {
    public Charizard(String apelido) {
        super(apelido, "Charizard", Tipo.FOGO, 3, 78, 84, 78, 100);
        adicionarAtaque(new Ataque("Scratch", 40, Tipo.NORMAL));
        adicionarAtaque(new Ataque("Flamethrower", 80, Tipo.FOGO));
        adicionarAtaque(new Ataque("Flare Blitz", 120, Tipo.FOGO));
        adicionarAtaque(new Ataque("Slash", 60, Tipo.NORMAL));
    }

    @Override
    public Pokemon evoluir() {
        // Charizard é a última evolução
        return this;
    }

    @Override
    public void realizarSom(){System.out.println("Char! Charizard!");}
}
