package br.senai.sp.jandira.ds1t.jokenpo.model;

import java.util.Random;
import java.util.Scanner;

public class Jokenpo {
    int jogadaDoUsuarioEmNumeros;
    String jogadaDoUsuario;
    int jogadaDoComputadorEmNumeros;
    String jogadaDoComputador;
    String jogarOutraVez;

    public void escolherJogada(){
        Scanner leitor = new Scanner(System.in);

        System.out.println("------------------------------------------------------");
        System.out.println("escolha uma opção:");
        System.out.println("(1)Pedra");
        System.out.println("(2)Papel");
        System.out.println("(3)Tesoura");
        System.out.println("------------------------------------------------------");

        System.out.print("Digite sua escolha: ");
        jogadaDoUsuarioEmNumeros = leitor.nextInt();

        mostrarEscolhaDoUsuario();
    }
    public void mostrarEscolhaDoUsuario(){

        if ( jogadaDoUsuarioEmNumeros == 1 ){
            jogadaDoUsuario = "Pedra";

        } else if ( jogadaDoUsuarioEmNumeros == 2) {
            jogadaDoUsuario = "Papel";

        }else if (jogadaDoUsuarioEmNumeros == 3){
            jogadaDoUsuario = "Tesoura";
        }else {
            System.out.println("Essa escolha é invalida!");
            escolherJogada();
        }
        System.out.println("Você escolheu: " + jogadaDoUsuario);

        realizarEcolhaDoComputador();
    }

    public void realizarEcolhaDoComputador(){
        Random random = new Random();

        jogadaDoComputadorEmNumeros = random.nextInt(3) +1;

        exibirEscolhaDoComputador();
    }

    public void exibirEscolhaDoComputador(){

        if ( jogadaDoComputadorEmNumeros == 1 ){
            jogadaDoComputador = "Pedra";

        } else if ( jogadaDoComputadorEmNumeros == 2) {
            jogadaDoComputador = "Papel";

        } else {
            jogadaDoComputador = "Tesoura";
        }
        System.out.println("O computador escolheu: " + jogadaDoComputador);

        decidirGanhador();
    }

    public void decidirGanhador(){

        if (jogadaDoUsuarioEmNumeros == 1 && jogadaDoComputadorEmNumeros == 1){
            System.out.println("* * * E M P A T E ! ! ! * * *");
        }else if (jogadaDoUsuarioEmNumeros == 1 && jogadaDoComputadorEmNumeros == 2){
            System.out.println("* * * V O C Ê P E R D E U ! ! ! * * *");
        }else if (jogadaDoUsuarioEmNumeros == 1 && jogadaDoComputadorEmNumeros == 3){
            System.out.println("* * * V O C Ê V E N C E U ! ! ! * * *");
        }else if (jogadaDoUsuarioEmNumeros == 2 && jogadaDoComputadorEmNumeros == 1){
            System.out.println("* * * V O C Ê V E N C E U ! ! ! * * *");
        }else if (jogadaDoUsuarioEmNumeros == 2 && jogadaDoComputadorEmNumeros == 2){
            System.out.println("* * * E M P A T E ! ! ! * * *");
        }else if (jogadaDoUsuarioEmNumeros == 2 && jogadaDoComputadorEmNumeros == 3){
            System.out.println("* * * V O C Ê P E R D E U ! ! ! * * *");
        }else if (jogadaDoUsuarioEmNumeros == 3 && jogadaDoComputadorEmNumeros == 1){
            System.out.println("* * * V O C Ê P E R D E U ! ! ! * * *");
        }else if (jogadaDoUsuarioEmNumeros == 3 && jogadaDoComputadorEmNumeros == 2){
            System.out.println("* * * V O C Ê V E N C E U ! ! ! * * *");
        }else {
            System.out.println("* * * E M P A T E ! ! ! * * *");
        }

        jogarNovamente();
    }

    public void jogarNovamente(){
        Scanner leitor = new Scanner(System.in);

        System.out.println("----------------------------------------------------------");
        System.out.print("Jogar Novamente (S/N)? ");
        jogarOutraVez = leitor.nextLine();


        if (jogarOutraVez.equalsIgnoreCase("n")){
            System.out.println();
            System.out.println("Obrigado Por jogar!!!");
            System.out.println("------------------------------------------------------");
        }else{
            escolherJogada();
        }
    }
}
