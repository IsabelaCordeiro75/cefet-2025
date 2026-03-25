package br.com.cefetmg.batalhapokemon.model.eletrico.luxio;

import br.com.cefetmg.batalhapokemon.model.Pokemon;
import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;


public class Shinx extends Pokemon {
    public Shinx(String apelido){
        super(
            apelido,
            "\u001B[93mShinx\u001B[0m",
            Tipo.ELETRICO,
            1,
            45,
            65,
            34,
            45
        );
        ////Adicionei os ataques do meu pokemon
        adicionarAtaque(new Ataque("Tackle", 40, Tipo.NORMAL));
        adicionarAtaque(new Ataque("Thunder Shock", 40, Tipo.ELETRICO));

    }


    @Override
    public Pokemon evoluir() {
        return new Luxio(this.getApelido());
    }
    //SOM
    @Override
    public void realizarSom(){
        System.out.println("🔈Shiiinx!");
    }
}
