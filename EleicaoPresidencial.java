import java.util.Scanner;

public class EleicaoPresidencial {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        // Contadores para cada opção
        int cand1 = 0, cand2 = 0, cand3 = 0, cand4 = 0;
        int nulos = 0;
        int brancos = 0;
        int totalEleitores = 10;

        System.out.println("=== SISTEMA DE VOTAÇÃO ===");
        System.out.println("Códigos: 1 a 4 (Candidatos) | 5 (Nulo) | 6 (Branco)");

        // Laço para colher o voto de 10 eleitores
        for (int i = 1; i <= totalEleitores; i++) {
            System.out.print("Eleitor " + i + ", digite seu voto: ");
            int voto = leitor.nextInt();

            // Estrutura de decisão para contabilizar os votos
            switch (voto) {
                case 1: cand1++; break;
                case 2: cand2++; break;
                case 3: cand3++; break;
                case 4: cand4++; break;
                case 5: nulos++; break;
                case 6: brancos++; break;
                default:
                    System.out.println("Voto inválido! (Não será contabilizado)");
                    break;
            }
        }

        // d) Cálculo dos percentuais
        // Multiplicamos por 100.0 para garantir que o resultado seja double
        double percNulos = (nulos * 100.0) / totalEleitores;
        double percBrancos = (brancos * 100.0) / totalEleitores;

        // Exibição dos resultados (a, b, c, d)
        System.out.println("\n--- RESULTADO DA APURAÇÃO ---");
        System.out.println("Candidato 1: " + cand1 + " voto(s)");
        System.out.println("Candidato 2: " + cand2 + " voto(s)");
        System.out.println("Candidato 3: " + cand3 + " voto(s)");
        System.out.println("Candidato 4: " + cand4 + " voto(s)");
        System.out.println("Votos Nulos: " + nulos);
        System.out.println("Votos em Branco: " + brancos);
        System.out.println("-----------------------------");
        System.out.printf("Percentual de Nulos: %.1f%%\n", percNulos);
        System.out.printf("Percentual de Brancos: %.1f%%\n", percBrancos);

        leitor.close();
    }
}