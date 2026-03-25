package br.com.cefetmg.batalhapokemon.model.planta.chikorita;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Meganium extends Pokemon {
    public Meganium(String apelido) {
        super(
            apelido,
            "\u001B[32mMeganium\u001B[0m",
            Tipo.PLANTA,
            3,
            90,
            72,
            95,
            80
        );

        // Ataques
        adicionarAtaque(new Ataque("Petal Dance", 96, Tipo.PLANTA));
        adicionarAtaque(new Ataque("Solar Beam", 96, Tipo.PLANTA));
        adicionarAtaque(new Ataque("Synthesis", 0, Tipo.PLANTA));
    }

    @Override
    public Pokemon evoluir() {
        return this;
    }

    @Override
    public void realizarSom() {
        System.out.println("🔈 Meganium! Blooming power!");
    } 
}
