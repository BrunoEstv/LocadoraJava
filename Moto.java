/**
 * Representa uma moto. Define as regras de cálculo de preço por hora e por diária.
 */
public class Moto extends Veiculo {

    // Taxas configuráveis para moto
    private static final double VALOR_HORA = 10.0; // R$ por hora
    private static final double VALOR_DIARIA = 70.0; // R$ por diária

    /**
     * Construtor da moto.
     *
     * @param modelo nome/modelo da moto
     * @param placa  placa da moto
     * @param ano    ano de fabricação
     */
    public Moto(String modelo, String placa, int ano) {
        super(modelo, placa, ano);
    }

    /**
     * Calcula o preço da locação da moto considerando horas ou diárias.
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
        return "Moto: " + super.toString();
    }
}
