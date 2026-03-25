package br.com.cefetmg.batalhapokemon.model.eletrico.luxio;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Luxio extends Pokemon {
    public Luxio(String apelido){
        super(
            apelido,
            "Luxio",
            Tipo.ELETRICO,
            2,
            60,
            85,
            49,
            60
        );
        ////Adicionei os ataques do meu pokemon
        adicionarAtaque(new Ataque("Bite", 60, Tipo.NORMAL));
        adicionarAtaque(new Ataque("Spark", 65, Tipo.ELETRICO));
        adicionarAtaque(new Ataque("Thunder Shock", 40, Tipo.ELETRICO));


    }


    @Override
    public Pokemon evoluir() {
        return new Luxray(this.getApelido());
    }

    //SOM
    @Override
    public void realizarSom(){
        System.out.println("🔈Luxio! Luxio!");
    }
}
