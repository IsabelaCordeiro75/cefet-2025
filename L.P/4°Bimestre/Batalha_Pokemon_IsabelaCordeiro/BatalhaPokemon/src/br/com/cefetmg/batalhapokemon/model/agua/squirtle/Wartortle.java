package br.com.cefetmg.batalhapokemon.model.agua.squirtle;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Wartortle extends Pokemon {
    public Wartortle(String apelido){
        super(
            apelido,
            "\u001B[36mWartortle\u001B[0m",
            Tipo.AGUA,
            2,
            59,
            50,
            80,
            58
        );
        ////Adicionei os ataques do meu pokemon
        adicionarAtaque(new Ataque("Water Gun", 40, Tipo.AGUA));
        adicionarAtaque(new Ataque("Bubble Beam", 65, Tipo.AGUA));
        adicionarAtaque(new Ataque("Bite", 60, Tipo.NORMAL));

    }


    @Override
    public Pokemon evoluir() {
        return new Blastoise(this.getApelido());
    }

    //SOM
    @Override
    public void realizarSom(){
        System.out.println("🔈Wartortle! Wartortle!");
    }
}