/**
 * Classe abstrata que representa uma moeda genérica.
 * Ela define o comportamento mínimo que qualquer moeda precisa ter:
 * - guardar um valor numérico
 * - saber se descrever (info)
 * - saber se converter para Real (converter)
 */
public abstract class Moeda {

    // Valor numérico da moeda (no próprio tipo: dólar, euro, real etc.)
    protected double valor;

    public Moeda(double valor) {
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    /**
     * Exibe as informações da moeda no console.
     * Cada tipo de moeda mostra de um jeito diferente.
     */
    public abstract void info();

    /**
     * Converte o valor desta moeda para Real (BRL).
     * Cada moeda tem sua própria lógica de conversão.
     */
    public abstract double converter();
}
