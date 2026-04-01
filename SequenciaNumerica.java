public class SequenciaNumerica {
    public static void main(String[] args) {
        
        // O laço começa em 100, continua enquanto i for maior ou igual a 1
        // e diminui 1 a cada iteração (i--)
        for (int i = 100; i >= 1; i--) {
            
            // Imprime o número. Usei um condicional simples apenas para 
            // formatar com vírgulas e não colocar uma vírgula no último número.
            if (i > 1) {
                System.out.print(i + ", ");
            } else {
                System.out.print(i + ".");
            }
        }
    }
}