/**
 * Implementação da moeda Euro (EUR).
 * Também usamos uma cotação fixa apenas para fins didáticos.
 */
public class Euro extends Moeda {

    private static final double COTACAO_EURO = 5.70;

    public Euro(double valor) {
        super(valor);
    }

    @Override
    public void info() {
        System.out.printf("Euro - € %.2f%n", this.valor);
    }

    @Override
    public double converter() {
        // Converte de euro para real usando a cotação definida.
        return this.valor * COTACAO_EURO;
    }
}
