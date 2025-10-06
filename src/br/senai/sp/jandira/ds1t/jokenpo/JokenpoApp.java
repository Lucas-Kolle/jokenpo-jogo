package br.senai.sp.jandira.ds1t.jokenpo;

import br.senai.sp.jandira.ds1t.jokenpo.model.Jokenpo;

public class JokenpoApp {
    public static void main(String[] args) {
        System.out.println("INICIANDO PROGRAMA...");

        Jokenpo jokenpo = new Jokenpo();
        jokenpo.escolherJogada();
    }
}
