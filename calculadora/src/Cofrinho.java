import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsável por guardar as moedas.
 * Aqui não importa o tipo exato da moeda, trabalhamos sempre com "Moeda"
 * para usar herança e polimorfismo.
 */
public class Cofrinho {

    private List<Moeda> listaMoedas;

    public Cofrinho() {
        this.listaMoedas = new ArrayList<>();
    }

    /**
     * Adiciona uma nova moeda ao cofrinho.
     */
    public void adicionar(Moeda m) {
        this.listaMoedas.add(m);
    }

    /**
     * Remove uma moeda com base no tipo escolhido e no valor informado.
     * Faz uma busca simples na lista e remove a primeira ocorrência compatível.
     */
    public boolean removerPorTipoEValor(int tipoMoeda, double valor) {
        for (int i = 0; i < listaMoedas.size(); i++) {
            Moeda m = listaMoedas.get(i);

            boolean tipoConfere = false;

            switch (tipoMoeda) {
                case 1:
                    tipoConfere = m instanceof Real;
                    break;
                case 2:
                    tipoConfere = m instanceof Dolar;
                    break;
                case 3:
                    tipoConfere = m instanceof Euro;
                    break;
                default:
                    // Tipo inválido, nem tenta remover
                    return false;
            }

            // Compara tipo + valor (com tolerância por causa de double)
            if (tipoConfere && Math.abs(m.getValor() - valor) < 0.0001) {
                listaMoedas.remove(i);
                return true;
            }
        }
        return false;
    }

    /**
     * Lista todas as moedas presentes no cofrinho.
     */
    public void listagemMoedas() {
        if (listaMoedas.isEmpty()) {
            System.out.println("O cofrinho está vazio.");
            return;
        }

        System.out.println("Moedas no cofrinho:");
        for (Moeda m : listaMoedas) {
            // Cada moeda sabe se descrever (polimorfismo)
            m.info();
        }
    }

    /**
     * Calcula o total em reais somando todas as moedas convertidas.
     */
    public double totalConvertido() {
        double total = 0;
        for (Moeda m : listaMoedas) {
            total += m.converter();
        }
        return total;
    }
}
