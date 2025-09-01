package ProjetoJogo;

public abstract class Personagem {

    protected String nome;
    protected int vida;
    protected int ataque;
    protected int defesa;

    public Personagem(String nome, int vida, int ataque, int defesa) {
        this.nome = nome;
        this.vida = vida;
        this.ataque = ataque;
        this.defesa = defesa;
    }

    public void atacar (Personagem alvo) {
        System.out.println(this.nome + " : ataque realizado!");
        alvo.receberDano(ataque);
    }

    public void receberDano(int dano) {
        boolean podeDefender = this.executarJogadaEspecial();
        int danoReal = dano;
        if (podeDefender) {
            danoReal = dano - defesa;
            System.out.println(this.nome + " : Defesa realizada!");
        }
        this.vida -= danoReal;
    }


    public boolean estaMorto() {
        return vida <= 0;

    }

    public String getNome() {
        return nome;
    }

    public void mostrarVida() {
        System.out.println(this.nome + " vida " + this.vida);
    }

    public void mostrarApresentacao() {

    }

    protected boolean executarJogadaEspecial() {
        long umOuDois = Math.round(1 + Math.random());

        if (umOuDois == 1) {
            return false;
        } else {
            return true;
        }
    }

    public abstract void usarAtaqueEspecial(Personagem alvo);
}