package sistemanotas;

import java.util.Scanner;

public class SistemaNotas {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Quantidade de alunos na turma: ");
        int alunos = scanner.nextInt();

        double[] notas = new double[alunos];

        for (int i = 0; i < alunos; i++) {
            System.out.println("Digite a nota do aluno: " + (i + 1) + ": ");
            notas[i] = scanner.nextDouble();
        }

        int i = 0;
        double soma = 0;
        double maior = notas[0];
        double menor = notas[0];

        while (i < alunos) {
            soma += notas[i];

            if (notas[i] > maior) {
                maior = notas[i];
            }

            if (notas[i] < menor) {
                menor = notas[i];
            }

            i++;
        }

        double media = soma / alunos;

        System.out.println("Média da turma: " + media);
        System.out.println("Maior nota: " + maior);
        System.out.println("Menor nota: " + menor);

        scanner.close();
    }
}