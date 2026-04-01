public class QuadradosNumericos {
    public static void main(String[] args) {
        
        // O laço começa em 15, vai até 100 e aumenta de 1 em 1
        for (int i = 15; i <= 100; i++) {
            
            // Calculamos o quadrado multiplicando o número por ele mesmo
            int quadrado = i * i;
            
            // Exibe o resultado conforme o modelo do exercício
            System.out.println("O quadrado de " + i + " é " + quadrado);
        }
    }
}