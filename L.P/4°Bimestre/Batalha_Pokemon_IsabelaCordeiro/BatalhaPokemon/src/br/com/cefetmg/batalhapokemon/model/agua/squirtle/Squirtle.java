package br.com.cefetmg.batalhapokemon.model.agua.squirtle;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Squirtle extends Pokemon {
    public Squirtle(String apelido){
        super(
            apelido,
            "\u001B[36mSquirtle\u001B[0m",
            Tipo.AGUA,
            1,
            44,
            38,
            65,
            43
        );
        ////Adicionei os ataques do meu pokemon
        adicionarAtaque(new Ataque("Tackle", 40, Tipo.NORMAL));
        adicionarAtaque(new Ataque("Water Gun", 40, Tipo.AGUA));

    }

    
    @Override
    public Pokemon evoluir() {
        return new Wartortle(this.getApelido());
    }

    //SOM
    @Override
    public void realizarSom(){
        System.out.println("🔈Squir-Squir! Squirtle!");
    }
}