package operacoes;

public class Subtracao implements OperacaoStrategy {
    @Override
    public double calcular(double a, double b) {
        return a - b;
    }
}