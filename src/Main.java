import java.util.Scanner;

public class Main {

    static class Equipe {
        String nome;
        int pontos;

        Equipe(String nome, int pontos) {
            this.nome = nome;
            this.pontos = pontos;
        }

        @Override
        public String toString() {
            return nome + " — " + pontos;
        }
    }

    public static void mergeSort(Equipe[] equipes, int inicio, int fim) {
        if (inicio >= fim) {
            return;
        }

        int meio = inicio + (fim - inicio) / 2;
        mergeSort(equipes, inicio, meio);
        mergeSort(equipes, meio + 1, fim);
        intercalar(equipes, inicio, meio, fim);
    }

    private static void intercalar(Equipe[] equipes, int inicio, int meio, int fim) {
        Equipe[] auxiliar = new Equipe[fim - inicio + 1];
        int i = inicio;
        int j = meio + 1;
        int k = 0;

        while (i <= meio && j <= fim) {
            if (vemAntesOuEmpata(equipes[i], equipes[j])) {
                auxiliar[k++] = equipes[i++];
            } else {
                auxiliar[k++] = equipes[j++];
            }
        }

        while (i <= meio) {
            auxiliar[k++] = equipes[i++];
        }

        while (j <= fim) {
            auxiliar[k++] = equipes[j++];
        }

        for (int p = 0; p < auxiliar.length; p++) {
            equipes[inicio + p] = auxiliar[p];
        }
    }

    // Ordem: maior pontuação primeiro; em empate, nome crescente.
    private static boolean vemAntesOuEmpata(Equipe a, Equipe b) {
        if (a.pontos != b.pontos) {
            return a.pontos > b.pontos;
        }
        return a.nome.compareToIgnoreCase(b.nome) <= 0;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        Equipe[] equipes = new Equipe[n];

        for (int i = 0; i < n; i++) {
            String nome = scanner.next();
            int pontos = scanner.nextInt();
            equipes[i] = new Equipe(nome, pontos);
        }

        mergeSort(equipes, 0, equipes.length - 1);

        for (int i = 0; i < equipes.length; i++) {
            System.out.println((i + 1) + ". " + equipes[i]);
        }

        scanner.close();
    }
}