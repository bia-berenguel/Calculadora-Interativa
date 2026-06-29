/**
 * Implementação da moeda Dólar (USD).
 * Para simplificar, usamos uma cotação fixa apenas para o trabalho.
 */
public class Dolar extends Moeda {

    // Cotação fixa de exemplo. Em um sistema real isso viria de uma API.
    private static final double COTACAO_DOLAR = 5.30;

    public Dolar(double valor) {
        super(valor);
    }

    @Override
    public void info() {
        System.out.printf("Dólar - US$ %.2f%n", this.valor);
    }

    @Override
    public double converter() {
        // Converte de dólar para real usando a cotação definida.
        return this.valor * COTACAO_DOLAR;
    }
}
