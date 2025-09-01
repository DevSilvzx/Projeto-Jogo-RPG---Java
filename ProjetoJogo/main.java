package ProjetoJogo;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Mostrar menu de herois

        heroi guerreiro = new heroi(
                "Guerreiro", 100, 20, 5,
                "Combate", 1, "Golpe", 1);

        heroi arqueiro = new heroi("Arqueiro", 90, 18, 8,
                "Combate a distancia", 3, "Flecha flamenjante", 1);


        heroi mago = new heroi("Mago", 80, 25, 10,
                "Magia", 1, "Fire ball", 2);


        //Usuario selecionado
        mostrarApresentacao(guerreiro, mago, arqueiro);
        System.out.println("Escolha o seu heroi: ");
        int menuOpcao = sc.nextInt();
        heroi heroiSelecionado = selecionarHeroi(menuOpcao, guerreiro, mago, arqueiro);

        Monstro dragao = new Monstro("Dragão", 100, 15, 5,
                2, "Cuspir Fogo", 0.2f);
        dragao.mostrarApresentacao();


        //turnos
        boolean jogoAcabou = false;
        do {
            
            RealizarTurnoHeroi(sc, heroiSelecionado, dragao);
            if (heroiSelecionado.estaMorto()){
                jogoAcabou = true;
                System.out.println("GAME OVER!");
            } else if (dragao.estaMorto()) {
                jogoAcabou = true;
                System.out.println("YOU WIN!");
            }else {
                jogoAcabou = false;
            }
            heroiSelecionado.mostrarVida();


            dragao.regenerarVida();
            dragao.atacar(heroiSelecionado);

            heroiSelecionado.mostrarVida();
            dragao.mostrarVida();

            if (heroiSelecionado.estaMorto()){
                jogoAcabou = true;
                System.out.println("GAME OVER!");
            } else if (dragao.estaMorto()) {
                jogoAcabou = true;
                System.out.println("YOU WIN!");
            }else {
                jogoAcabou = false;
            }

        }while (!jogoAcabou);

    }

    private static void RealizarTurnoHeroi(Scanner sc, heroi heroiSelecionado, Monstro dragao) {
        System.out.println("SEU TURNO ");
        System.out.println("1. ATACAR / 2. Usar habilidade especial / 3. Beber poção de vida");
        int escolha = sc.nextInt();
        switch (escolha) {
            case 1:
                heroiSelecionado.atacar(dragao);
                break;
                case 2:
                    heroiSelecionado.usarAtaqueEspecial(dragao);
                    break;
                    case 3:
                        heroiSelecionado.usarPocaoVida();
                        break;
        }
    }


    private static heroi selecionarHeroi(int menuOpcao, heroi guerreiro, heroi mago, heroi arqueiro) {
        return switch (menuOpcao) {
            case 1 -> guerreiro;
            case 2 -> mago;
            case 3 -> arqueiro;
            default -> null;
        };
    }


    private static void mostrarApresentacao(heroi guerreiro, heroi mago, heroi arqueiro) {
        System.out.println("Herois disponiveis: ");
        System.out.println("1 - ");
        guerreiro.mostrarApresentacao();

        System.out.println("2 - ");
        mago.mostrarApresentacao();

        System.out.println("3 - ");
        arqueiro.mostrarApresentacao();
    }





}
