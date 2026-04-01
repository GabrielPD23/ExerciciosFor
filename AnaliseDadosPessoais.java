import java.util.Scanner;

public class AnaliseDadosPessoais {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        // Variáveis de controle
        int qtdMaiores50 = 0;           // Para o item (a)
        double somaAlturas10a20 = 0;    // Para o item (b)
        int contAlturas10a20 = 0;       // Para o item (b)
        int pesoInferior40 = 0;         // Para o item (c)

        for (int i = 1; i <= 10; i++) {
            System.out.println("--- Pessoa " + i + " ---");
            System.out.print("Idade: ");
            int idade = leitor.nextInt();
            System.out.print("Altura (ex: 1,70): ");
            double altura = leitor.nextDouble();
            System.out.print("Peso (kg): ");
            double peso = leitor.nextDouble();

            // a) Quantidade de pessoas maiores de 50 anos
            if (idade > 50) {
                qtdMaiores50++;
            }

            // b) Média das alturas entre 10 e 20 anos
            if (idade >= 10 && idade <= 20) {
                somaAlturas10a20 += altura;
                contAlturas10a20++;
            }

            // c) Porcentagem de pessoas com peso inferior a 40kg
            if (peso < 40) {
                pesoInferior40++;
            }
        }

        // Cálculos finais
        double mediaAlturas = (contAlturas10a20 > 0) ? somaAlturas10a20 / contAlturas10a20 : 0;
        double porcentagemPesoBaixo = (pesoInferior40 * 100.0) / 10;

        // Exibição dos resultados
        System.out.println("\n========= RESULTADO FINAL =========");
        System.out.println("a) Pessoas com mais de 50 anos: " + qtdMaiores50);
        
        if (contAlturas10a20 > 0) {
            System.out.printf("b) Média das alturas (10-20 anos): %.2fm\n", mediaAlturas);
        } else {
            System.out.println("b) Ninguém na faixa de 10 a 20 anos cadastrado.");
        }
        
        System.out.printf("c) Porcentagem com peso < 40kg: %.1f%%\n", porcentagemPesoBaixo);
        System.out.println("===================================");

        leitor.close();
    }
}