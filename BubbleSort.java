import java.util.Scanner;

public class BubbleSort{
    public static void main(String[] args){

        //Estrutura de ordenação bubble-sort

        //Logica: A logica por trás dessa estrutura, como o nome ja diz bubble(bolha)
        //percorre em formato circulo, verifica se a primeira posição é maior que a segunda
        //se maior faz a troca de posições.

        Scanner sc = new Scanner(System.in);

        int[] vetor = {98, 54, 62, 16, 53, 88, 12, 2, 97, 61};

        for (int i : vetor) {
            System.out.print(" " + i);
        }

        System.out.println();
        System.out.println("Vetor ordenado com a estrutura Bubble-sort:");
        for(int i=0; i<vetor.length; i++){
            for(int j=0; j<vetor.length-1; j++){
                if (vetor[j] > vetor[j+1]) {
                     int aux = vetor[j];
                     vetor[j] = vetor[j+1];
                     vetor[j+1] = aux;
                }               
            }
        }

        for (int i : vetor) {
            System.out.print(" " + i);
        }

        sc.close();
    }
}