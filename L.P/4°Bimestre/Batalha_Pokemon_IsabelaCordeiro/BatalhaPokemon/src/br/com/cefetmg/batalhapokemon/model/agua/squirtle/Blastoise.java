package br.com.cefetmg.batalhapokemon.model.agua.squirtle;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Blastoise extends Pokemon {
    public Blastoise(String apelido){
        super(
            apelido,
            "\u001B[36mBlastoise\u001B[0m",
            Tipo.AGUA,
            3,
            79,
            66,
            100,
            78
        );
        ////Adicionei os ataques do meu pokemon
        adicionarAtaque(new Ataque("Water Gun", 40, Tipo.AGUA));
        adicionarAtaque(new Ataque("Bubble Beam", 65, Tipo.AGUA));
        adicionarAtaque(new Ataque("Bite", 60, Tipo.NORMAL));

    }

    @Override
    public Pokemon evoluir() {
        return this;
    }
    //SOM
    @Override
    public void realizarSom(){
        System.out.println("� Blastoise! Hydro roar!");
    }
}