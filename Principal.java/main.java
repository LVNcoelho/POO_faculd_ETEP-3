import operacoes.*;

public class Principal {
    public static void main(String[] args) {
        CalculadoraContext calculadora = new CalculadoraContext();
        double num1 = 10.0;
        double num2 = 5.0;

        System.out.println("=== Calculadora com Design Pattern Strategy ===");

        // Teste de Soma
        calculadora.setStrategy(new Soma());
        System.out.println("Soma (" + num1 + " + " + num2 + "): " + calculadora.executarCalculo(num1, num2));

        // Teste de Subtração
        calculadora.setStrategy(new Subtracao());
        System.out.println("Subtração (" + num1 + " - " + num2 + "): " + calculadora.executarCalculo(num1, num2));

        // Teste de Multiplicação
        calculadora.setStrategy(new Multiplicacao());
        System.out.println("Multiplicação (" + num1 + " * " + num2 + "): " + calculadora.executarCalculo(num1, num2));

        // Teste de Divisão
        calculadora.setStrategy(new Divisao());
        System.out.println("Divisão (" + num1 + " / " + num2 + "): " + calculadora.executarCalculo(num1, num2));
    }
}