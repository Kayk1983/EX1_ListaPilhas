package view;

import controller.PilhaController;

public class Main {

    public static void main(String[] args) {

        int[] vetor = {0, 5, 7, -4, 3, 5, -2, -1, 10, 4, 3, -6, 2, -9, 1, -5};

        PilhaController pc = new PilhaController();

        int resultado = pc.processaVetor(vetor);

        System.out.println("Quantidade de elementos na pilha: " + resultado);
    }
}