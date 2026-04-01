import java.util.Scanner;

public class MediaAlturas {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        
        double somaAlturas = 0;
        int contadorPessoasMais50 = 0;

        // O laço executa 10 vezes (para 10 pessoas)
        for (int i = 1; i <= 10; i++) {
            System.out.println("--- Pessoa " + i + " ---");
            System.out.print("Digite a idade: ");
            int idade = leitor.nextInt();
            
            System.out.print("Digite a altura (ex: 1,75): ");
            double altura = leitor.nextDouble();

            // Verificamos a condição: idade maior que 50
            if (idade > 50) {
                somaAlturas += altura;       // Acumula a altura
                contadorPessoasMais50++;     // Incrementa o contador
            }
        }

        // Calculamos e mostramos a média apenas se houver pessoas com mais de 50 anos
        if (contadorPessoasMais50 > 0) {
            double media = somaAlturas / contadorPessoasMais50;
            System.out.println("\n--- Resultado ---");
            System.out.printf("A média das alturas das pessoas com mais de 50 anos é: %.2fm", media);
        } else {
            System.out.println("\nNenhuma pessoa com mais de 50 anos foi cadastrada.");
        }

        leitor.close();
    }
}