package operacoes;

public class CalculadoraContext {
    private OperacaoStrategy strategy;

    public void setStrategy(OperacaoStrategy strategy) {
        this.strategy = strategy;
    }

    public double executarCalculo(double a, double b) {
        if (strategy == null) {
            throw new IllegalStateException("Nenhuma estratégia de operação foi definida.");
        }
        return strategy.calcular(a, b);
    }
}