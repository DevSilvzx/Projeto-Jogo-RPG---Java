package ProjetoJogo;

public class heroi extends Personagem{


    private String classe;
    private int qtdAtqEspecial;
    private String nomeAtq;
    private int qtdPocaoVida;

    public heroi(String nome, int vida, int ataque, int defesa, String classe, int qtdAtqEspecial, String nomeAtq, int qtdPocaoVida) {
        super(nome, vida, ataque, defesa);

        this.classe = classe;
        this.qtdAtqEspecial = qtdAtqEspecial;
        this.nomeAtq = nomeAtq;
        this.qtdPocaoVida = qtdPocaoVida;
        this.classe = classe;
        this.qtdAtqEspecial = qtdAtqEspecial;
        this.nomeAtq = nomeAtq;
        this.qtdPocaoVida = qtdPocaoVida;

    }



    public void usarPocaoVida(){
        this.vida += 50;
       this.qtdPocaoVida --;
    }

    @Override
    public void mostrarApresentacao() {
        System.out.println(this.nome + " "+
                "(vida: "+ this.vida + " " +
                "Ataque: " +  this.ataque+ " " +
                "Defesa: "+ this.defesa + " " +
                "Especial: "+ this.qtdAtqEspecial + " " +
                "Poção de vida: "+ this.qtdPocaoVida+ " " );
    }

    @Override
    public void usarAtaqueEspecial(Personagem alvo) {
        boolean executarJogadaEspecial = this.executarJogadaEspecial();

        if (executarJogadaEspecial && qtdAtqEspecial > 0){
            int danoEspecial = (int) (this.ataque * 0.1);
           alvo.receberDano(danoEspecial);
            System.out.println(this.nomeAtq + " Ataque realizado ");
            this.qtdAtqEspecial --;
        }else {
            System.out.println(" Arrgg! Ataque especial não realizado");
        }
    }


}
