import java.util.Scanner; // Importamos a ferramenta para ler o teclado

public class SequenciaAteLido {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        
        // Solicita o número ao usuário
        System.out.print("Digite um número: ");
        int numeroLido = leitor.nextInt();
        
        System.out.print("Sequência: ");
        
        // O laço começa em 1 e vai até o valor que o usuário digitou
        for (int i = 1; i <= numeroLido; i++) {
            System.out.print(i + " ");
        }
        
        // Fecha o leitor (boa prática)
        leitor.close();
    }
}