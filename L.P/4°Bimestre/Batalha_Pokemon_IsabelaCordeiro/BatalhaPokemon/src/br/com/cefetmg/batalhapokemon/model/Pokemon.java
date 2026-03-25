package br.com.cefetmg.batalhapokemon.model;

import br.com.cefetmg.batalhapokemon.model.dtos.Ataque;
import br.com.cefetmg.batalhapokemon.model.enums.Tipo;
import java.util.ArrayList;
import java.util.List;

public abstract class Pokemon {
    // Atributos fixos
    private String apelido;
    protected String especie;
    protected Tipo tipo;
    protected int nivelEvolucao; // 1 (Base), 2, 3 (Max)

    // Status dinâmicos
    protected double vida;
    protected double vidaMaxima;
    protected double ataque;
    protected double defesa;
    protected double velocidade;

    // Lógica do Trabalho
    protected int experiencia = 0;
    protected int pocoes = 0; // Começa com 0
    protected int contadorAtaquesBemSucedidos = 0;

    private List<Ataque> ataques = new ArrayList<>();

    public Pokemon(String apelido, String especie, Tipo tipo, int nivelEvolucao, double vidaMaxima, double ataque, double defesa, double velocidade) {
        this.apelido = apelido;
        this.especie = especie;
        this.tipo = tipo;
        this.nivelEvolucao = nivelEvolucao;
        this.vidaMaxima = vidaMaxima;
        this.vida = vidaMaxima;
        this.ataque = ataque;
        this.defesa = defesa;
        this.velocidade = velocidade;
    }


    // --- Lógica de Batalha ---

    public void atacar(Pokemon oponente, Ataque golpe) {
        System.out.printf("⚔️ %s usou %s!%n", this.apelido, golpe.nome());

        double multiplicador = Tipo.obterMultiplicador(golpe.tipo(), oponente.getTipo());

        // Feedback visual e Cálculo de XP
        int xpGanho = 15; // XP Neutro padrão
        if (multiplicador > 1.0) {
            System.out.println("🔥 Foi super efetivo!");
            xpGanho = 20;
        } else if (multiplicador < 1.0 && multiplicador > 0) {
            System.out.println("🛡️ Não foi muito efetivo...");
            xpGanho = 10;
        } else {
            System.out.println("😐 Dano normal.");
        }

        // Dano: (Atk * Poder / 30) - (Def / 3) * Multiplicador
        // Ajuste: aumentamos o divisor de 20 -> 30 para reduzir o impacto do ataque em ~33%.
        double danoBase = (this.ataque * (double) golpe.poder() / 30);
        double danoReal = Math.max(1, (danoBase - (oponente.getDefesa() / 3)) * multiplicador);

        // Ao invés de aplicar o dano diretamente, passamos o atacante e o golpe para que o defensor possa reagir
        oponente.receberDano(danoReal, this, golpe);

        // Lógica de Recompensa (Poção e XP)
        this.contadorAtaquesBemSucedidos++;
        if (this.contadorAtaquesBemSucedidos % 2 == 0) {
            this.pocoes++;
            System.out.println("💊 " + this.apelido + " ganhou uma Poção de Cura por bons ataques!");
        }

        ganharExperiencia(xpGanho);
    }

    /**
     * Recebe dano, mas antes permite que o Pokémon defensor tente aplicar sua defesa.
     * @param dano dano calculado pelo atacante
     * @param atacante instância do Pokémon atacante (pode ser usada em decisões defensivas)
     * @param golpe o Ataque usado, caso a defesa queira reagir ao tipo
     */
    public void receberDano(double dano, Pokemon atacante, br.com.cefetmg.batalhapokemon.model.dtos.Ataque golpe) {
        double danoAposDefesa = aplicarDefesaAntesDeDano(dano, atacante, golpe);

        this.vida -= danoAposDefesa;
        System.out.printf("\n💥 %s recebeu \u001B[31m%.1f de dano\u001B[0m. (VIDA: %.1f/%.1f)%n", this.apelido, danoAposDefesa, Math.max(0, this.vida), this.vidaMaxima);
    }

    public boolean usarPocao() {
        if (this.pocoes > 0) {
            this.pocoes--;
            double cura = 20.0;
            this.vida += cura;
            if (this.vida > this.vidaMaxima) this.vida = this.vidaMaxima;
            System.out.printf("✨ %s usou uma poção! Recuperou \u001B[93m%.1f VIDA\u001B[0m. (Restam %d poções)%n", this.apelido, cura, this.pocoes);
            return true;
        } else {
            System.out.println("❌ Você não tem poções!");
            return false;
        }
    }

    // --- Lógica de Evolução ---

    private void ganharExperiencia(int xp) {
        this.experiencia += xp;
        System.out.printf("🎓 %s ganhou \u001B[32m%d XP\u001B[0m. (Total: %d/100)%n", this.apelido, xp, this.experiencia);
    }

    /**
     * Verifica se deve evoluir. Se sim, retorna a NOVA instância.
     * Se não, retorna 'this' (a própria instância atual).
     */
    public Pokemon tentarEvoluir() {
        if (this.experiencia >= 100 && this.nivelEvolucao < 3) {
            System.out.println("\n✨✨ O QUE? " + this.apelido + " ESTÁ EVOLUINDO! ✨✨");
            Pokemon evoluido = evoluir(); // Método abstrato implementado pelos filhos

            // Transfere o estado importante
            evoluido.pocoes = this.pocoes;
            // Reseta XP ou transfere excedente (opcional, aqui reseta para o novo nível)
            evoluido.experiencia = 0;

            // Mantém a porcentagem de vida atual ou cura? Vamos curar na evolução (bônus)
            System.out.println("🎉 " + this.apelido + " se tornou um " + evoluido.especie + "!\n");
            return evoluido;
        }
        return this;
    }

    // --- Defesa ---
    /**
     * Tenta aplicar uma defesa ao receber um ataque. Retorna o dano efetivo após mitigação.
     * Estrategia simples: existe chance de bloquear totalmente com base em `defesa`; caso não bloqueie,
     * reduz parte do dano proporcional à `defesa`.
     */
    protected double aplicarDefesaAntesDeDano(double dano, Pokemon atacante, Ataque golpe) {
        // Chance de bloquear completamente (até 40% dependendo da defesa)
        double blockChance = Math.min(0.40, this.defesa / 250.0);
        if (Math.random() < blockChance) {
            System.out.println("🛡️ " + this.getApelido() + " bloqueou totalmente o ataque!");
            return 0.0;
        }

        // Mitigação parcial: de 10% a até 70% dependendo da defesa
        double mitigacao = Math.min(0.70, 0.10 + (this.defesa / 250.0));
        double danoReduzido = Math.max(1.0, dano * (1.0 - mitigacao));

        if (mitigacao >= 0.5) {
            System.out.println("🛡️ " + this.getApelido() + " mitigou muito do dano (" + Math.round(mitigacao*100) + "%).");
        } else if (mitigacao > 0.15) {
            System.out.println("🛡️ " + this.getApelido() + " reduziu parte do dano (" + Math.round(mitigacao*100) + "%).");
        }

        return danoReduzido;
    }

    // Métodos abstratos e auxiliares
    public abstract Pokemon evoluir();
    public abstract void realizarSom();

    public void adicionarAtaque(Ataque a) { ataques.add(a); }

    // Getters
    public boolean estaVivo() { return vida > 0; }
    public double getVelocidade() { return velocidade; }
    public String getApelido() { return apelido; }
    public String getEspecie() { return especie; }
    public List<Ataque> getAtaques() { return ataques; }
    public double getDefesa() { return defesa; }
    public Tipo getTipo() { return tipo; }
    public int getNivelEvolucao() { return nivelEvolucao; }
    public int getPocoes() { return pocoes; }
    public double getVida() { return vida; }
    public double getVidaMaxima() {
        return this.vidaMaxima;
    }

    // --- Cura/Regeneração por turno ---
    /**
     * Cura uma pequena quantidade de vida a cada turno. Não revive pokémon.
     * Agora cura 5% da vida máxima com mínimo de 3 HP por turno.
     */
    public void regenTurno() {
        // Cura 5% da vida máxima por turno, com mínimo de 3 HP.
        double cura = Math.max(3.0, Math.round(this.vidaMaxima * 0.05));
        if (!estaVivo()) return; // não regenera pokémon desmaiado
        if (this.vida >= this.vidaMaxima) return; // já cheio

        double antes = this.vida;
        this.vida = Math.min(this.vidaMaxima, this.vida + cura);
        double ganho = this.vida - antes;
        if (ganho > 0.0) {
            System.out.printf("✨ %s recuperou %.0f de VIDA por turno. (VIDA: %.1f/%.1f)%n", this.apelido, ganho, this.vida, this.vidaMaxima);
        }
    }

    // Construtor protegido para cópia de dados na evolução
    protected void copiarDados(Pokemon antigo) {
        this.pocoes = antigo.pocoes;
        // Vida enche na evolução
    }

    @Override
    public String toString() {
        return "Pokemon: " + apelido + " (" + especie + ") | VIDA: " + vida + "/" + vidaMaxima;
    }

}