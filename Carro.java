/**
 * Representa um carro. Define as regras de cálculo de preço por hora e por diária.
 */
public class Carro extends Veiculo {

    // Taxas configuráveis para carro
    private static final double VALOR_HORA = 20.0; // R$ por hora
    private static final double VALOR_DIARIA = 150.0; // R$ por diária

    /**
     * Construtor do carro.
     *
     * @param modelo nome/modelo do carro
     * @param placa  placa do carro
     * @param ano    ano de fabricação
     */
    public Carro(String modelo, String placa, int ano) {
        super(modelo, placa, ano);
    }

    /**
     * Calcula o preço da locação do carro considerando horas ou diárias.
     */
    @Override
    public double calcularPreco(int quantidade, Periodo periodo) {
        if (periodo == Periodo.HORA) {
            return quantidade * VALOR_HORA;
        } else {
            return quantidade * VALOR_DIARIA;
        }
    }

    /** Compatibilidade: calcula preço considerando número de horas. */
    @Override
    public double calcularPreco(int horas) {
        return calcularPreco(horas, Periodo.HORA);
    }

    @Override
    public String toString() {
        return "Carro: " + super.toString();
    }
}
