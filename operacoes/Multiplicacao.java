package operacoes;

public class Multiplicacao implements OperacaoStrategy {
    @Override
    public double calcular(double a, double b) {
        return a * b;
    }
}