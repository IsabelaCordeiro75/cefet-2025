package br.com.cefetmg.batalhapokemon.model.planta.gloom;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Oddish extends Pokemon {
    public Oddish(String apelido) {
        super(
            apelido,
            "\u001B[32mOddish\u001B[0m",
            Tipo.PLANTA,
            1,
            45,
            50,
            55,
            35
        );

        // Ataques
        adicionarAtaque(new Ataque("Absorb", 40, Tipo.PLANTA));
        adicionarAtaque(new Ataque("Poison Powder", 20, Tipo.PLANTA));
        adicionarAtaque(new Ataque("Acid", 40, Tipo.PLANTA));
    }

    @Override
    public Pokemon evoluir() {
        return new Gloom(this.getApelido());
    }

    @Override
    public void realizarSom() {
        System.out.println("🔈 Oddish! Sniff-sniff!");
    } 
}
