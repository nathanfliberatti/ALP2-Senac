package insertionSort;

import java.util.Random;

public class Exemplo1 {

    final static int TAM = 10; // Declara o tamanho do vetor

    public static void main(String[] args) {
        int vVetor[] = new int[TAM];
        int vAux;
        Random random = new Random();

        System.out.println("\nNúmeros sorteados!\n");

        // Preenche o vetor com valores aleatórios
        for (vAux = 0; vAux < TAM; vAux++) {
            vVetor[vAux] = random.nextInt(100);
            System.out.println(vVetor[vAux]);
        }

        System.out.println("\nNúmeros ordenados!\n");

        // Chama a função de Ordenação
        fInsertion_Sort(vVetor);

        // Exibe o vetor ordenado
        for (vAux = 0; vAux < TAM; vAux++) {
            System.out.println(vVetor[vAux]);
        }
    }

    private static void fInsertion_Sort(int[] pVetor) {
        int vAux;
        int vTemp;
        int vTroca;

        // vAux começa na posição 1 do vetor e vai até a última posição
        for (vAux = 1; vAux < TAM; vAux++) {
            vTemp = vAux; // vTemp recebe a posição atual

            // Enquanto o valor na posição "vTemp" for menor que o valor anterior, ocorre a troca
            while (pVetor[vTemp] < pVetor[vTemp - 1]) {
                vTroca = pVetor[vTemp];
                pVetor[vTemp] = pVetor[vTemp - 1];
                pVetor[vTemp - 1] = vTroca;
                vTemp--; // Decrementa vTemp

                // Quando vTemp chegar na posição 0, o laço while para
                if (vTemp == 0) {
                    break;
                }
            }
        }
    }
}