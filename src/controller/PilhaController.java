package controller;

import model.PilhaInt;

public class PilhaController {

    public int processaVetor(int[] vetor) {

        PilhaInt pilha = new PilhaInt();

        for (int i = 0; i < vetor.length; i++) {

            int valor = vetor[i];

            if (valor >= 0) {
                pilha.push(valor);
            } else {
                try {
                    int v1 = pilha.pop();
                    int v2 = pilha.pop();
                    int soma = v1 + v2;

                    pilha.push(valor);
                    pilha.push(soma);

                } catch (Exception e) {
                    System.out.println("Erro: pilha com menos de 2 elementos");
                }
            }
        }

        return pilha.size();
    }
}