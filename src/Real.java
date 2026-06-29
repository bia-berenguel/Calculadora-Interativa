/**
 * Implementação da moeda Real (BRL).
 * Aqui a conversão é simples, pois ela já está em reais.
 */
public class Real extends Moeda {

    public Real(double valor) {
        super(valor);
    }

    @Override
    public void info() {
        System.out.printf("Real - R$ %.2f%n", this.valor);
    }

    @Override
    public double converter() {
        // Como já está em reais, só devolvemos o mesmo valor.
        return this.valor;
    }
}
