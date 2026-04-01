import java.util.Scanner;

public class SistemaNotas {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        
        // Variáveis para os totais (Contadores)
        int aprovados = 0;
        int exame = 0;
        int reprovados = 0;
        
        // Variável para somar todas as médias (Acumulador)
        double somaDasMediasClasse = 0;

        for (int i = 1; i <= 6; i++) {
            System.out.println("\n--- Aluno " + i + " ---");
            System.out.print("Digite a nota 1: ");
            double n1 = leitor.nextDouble();
            System.out.print("Digite a nota 2: ");
            double n2 = leitor.nextDouble();

            // a) Cálculo da média aritmética do aluno
            double mediaAluno = (n1 + n2) / 2;
            somaDasMediasClasse += mediaAluno; // Acumula para a média da classe
            
            System.out.printf("Média: %.1f -> ", mediaAluno);

            // b) Verificação do status
            if (mediaAluno <= 3) {
                System.out.println("REPROVADO");
                reprovados++;
            } else if (mediaAluno < 7) {
                System.out.println("EXAME");
                exame++;
            } else {
                System.out.println("APROVADO");
                aprovados++;
            }
        }

        // f) Cálculo da média da classe
        double mediaClasse = somaDasMediasClasse / 6;

        // Exibição dos resultados finais (c, d, e, f)
        System.out.println("\n========= RESULTADO FINAL =========");
        System.out.println("Total de aprovados: " + aprovados);
        System.out.println("Total de alunos de exame: " + exame);
        System.out.println("Total de reprovados: " + reprovados);
        System.out.printf("Média geral da classe: %.2f\n", mediaClasse);
        System.out.println("===================================");

        leitor.close();
    }
}