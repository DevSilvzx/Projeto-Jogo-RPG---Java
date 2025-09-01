package ProjetoJogo;

public class Monstro  extends Personagem{

    private int qtdRegeneracaoVida;
    private String nomePoderEspecial;
    private float multiplicadorDanoEspecial;

    public Monstro(String nome, int vida, int ataque, int defesa, int qtdRegeneracaoVida, String nomePoderEspecial, float multiplicadorDanoEspecial) {
        super(nome, vida, ataque, defesa);
        this.qtdRegeneracaoVida = qtdRegeneracaoVida;
        this.nomePoderEspecial = nomePoderEspecial;
        this.multiplicadorDanoEspecial = multiplicadorDanoEspecial;
    }

    public void regenerarVida(){
        this.vida += qtdRegeneracaoVida;
    }



    @Override
    public void mostrarApresentacao() {
        System.out.println("Dragão guardião");
        System.out.println("Vida: " + this.vida + " " +
                "Ataque: " + this.ataque + " " +
                "Defesa: " + this.defesa + " " +
                "Regeneracao vida: " + this.qtdRegeneracaoVida + " " +
                "Nome Poder Especial: " + this.nomePoderEspecial);
    }

    @Override
    public void atacar(Personagem alvo) {
        boolean viraAtqEspecial = this.executarJogadaEspecial();
        if (viraAtqEspecial) {
            this.usarAtaqueEspecial(alvo);
        }else {
            super.atacar(alvo);
        }
    }

    @Override
    public void usarAtaqueEspecial(Personagem alvo) {
        boolean executarJogadaEspecial = this.executarJogadaEspecial();
        if (executarJogadaEspecial) {
            int danoEspecial = this.ataque +  ((int) (this.ataque * this.multiplicadorDanoEspecial));
            alvo.receberDano(danoEspecial);
            System.out.println(this.nome + ": Ataque especial " + this.nomePoderEspecial + " realizado!");
        } else {
            System.out.println(this.nome + ": AAAAAHHHHH!! Você deu sorte!!");
        }



    }
}
