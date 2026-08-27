package operacoes;

public class Soma implements OperacaoStrategy {
    @Override
    public double calcular(double a, double b) {
        return a + b;
    }
}