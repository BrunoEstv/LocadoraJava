/**
 * Representa uma locação: associa um cliente, um veículo e o período da locação.
 */
public class Locacao {

    /** Cliente que realizou a locação. */
    Cliente cliente;

    /** Veículo alugado. */
    Veiculo veiculo;

    /** Quantidade: número de horas ou número de diárias conforme {@code periodo}. */
    int quantidade;

    /** Indica se a locação é por hora ou por diária. */
    Periodo periodo;

    /**
     * Cria uma nova locação.
     *
     * @param cliente   cliente que alugou
     * @param veiculo   veículo alugado
     * @param quantidade número de horas ou número de diárias
     * @param periodo   tipo do período (HORA ou DIARIA)
     */
    public Locacao(Cliente cliente, Veiculo veiculo, int quantidade, Periodo periodo) {
        this.cliente = cliente;
        this.veiculo = veiculo;
        this.quantidade = quantidade;
        this.periodo = periodo;
    }

    /**
     * Calcula o valor total da locação delegando ao veículo (polimorfismo).
     *
     * @return valor total da locação
     */
    public double calcularTotal() {
        return veiculo.calcularPreco(quantidade, periodo);
    }

    @Override
    public String toString() {
        String tipo = (periodo == Periodo.HORA) ? "Horas" : "Diárias";
        return "Cliente: " + cliente +
                "\nVeículo: " + veiculo +
                "\n" + tipo + ": " + quantidade +
                "\nTotal: R$ " + calcularTotal();
    }
}
