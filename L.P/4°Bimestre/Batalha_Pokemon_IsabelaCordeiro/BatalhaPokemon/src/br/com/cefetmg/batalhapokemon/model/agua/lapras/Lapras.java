package br.com.cefetmg.batalhapokemon.model.agua.lapras;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;

public class Lapras extends Pokemon {
    public Lapras(String apelido){
        super(
            apelido,
            "\u001B[36mLapras\u001B[0m",
            Tipo.AGUA,
            1,
            130,
            68,
            80,
            60
        );
        ////Adicionei os ataques do meu pokemon
        adicionarAtaque(new Ataque("Water Gun", 40, Tipo.AGUA));
        adicionarAtaque(new Ataque("Surf", 72, Tipo.AGUA));
        adicionarAtaque(new Ataque("Ice Beam", 72, Tipo.AGUA));
        adicionarAtaque(new Ataque("Body Slam", 85, Tipo.NORMAL));
    }



    @Override
    public Pokemon evoluir(){
        return this; //pq ele n tem evolucoes
    }

    @Override
    public void realizarSom(){
        System.out.println("🔈Lap-Lap! Lapras!");
    }
}
