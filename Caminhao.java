/**
 * Representa um caminhão. Define as regras de cálculo de preço por hora e por diária.
 */
public class Caminhao extends Veiculo {

    // Taxas configuráveis para caminhão
    private static final double VALOR_HORA = 35.0; // R$ por hora
    private static final double VALOR_DIARIA = 300.0; // R$ por diária

    public Caminhao(String modelo, String placa, int ano) {
        super(modelo, placa, ano);
    }

    @Override
    public double calcularPreco(int quantidade, Periodo periodo) {
        if (periodo == Periodo.HORA) {
            return quantidade * VALOR_HORA;
        } else {
            return quantidade * VALOR_DIARIA;
        }
    }

    @Override
    public double calcularPreco(int horas) {
        return calcularPreco(horas, Periodo.HORA);
    }

    @Override
    public String toString() {
        return "Caminhão: " + super.toString();
    }
}
