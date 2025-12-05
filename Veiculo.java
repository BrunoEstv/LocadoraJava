/**
 * Classe abstrata que representa um veículo genérico.
 * Subclasses devem implementar a lógica de cálculo de preço
 * considerando o tipo de período (hora ou diária).
 */
public abstract class Veiculo {

    /** Modelo do veículo (por exemplo: "Fiat Uno"). */
    protected String modelo;

    /** Placa do veículo. */
    protected String placa;

    /** Ano de fabricação do veículo. */
    protected int ano;

    /**
     * Construtor da classe Veiculo.
     *
     * @param modelo nome/modelo do veículo
     * @param placa  placa do veículo
     * @param ano    ano de fabricação
     */
    public Veiculo(String modelo, String placa, int ano) {
        this.modelo = modelo;
        this.placa = placa;
        this.ano = ano;
    }

    /**
     * Calcula o preço da locação para uma quantidade e um período (hora/diária).
     *
     * @param quantidade número de horas ou número de diárias, conforme o parâmetro {@code periodo}
     * @param periodo    tipo do período (HORA ou DIARIA)
     * @return valor total da locação
     */
    public abstract double calcularPreco(int quantidade, Periodo periodo);

    /**
     * Compatibilidade: calcula preço considerando que o inteiro passado é número de horas.
     * Internamente delega para {@link #calcularPreco(int, Periodo)} com {@code Periodo.HORA}.
     *
     * @param horas número de horas
     * @return valor total para as horas informadas
     */
    public double calcularPreco(int horas) {
        return calcularPreco(horas, Periodo.HORA);
    }

    /**
     * Retorna uma string com as informações do veículo.
     */
    @Override
    public String toString() {
        return modelo + " - Placa: " + placa + " - Ano: " + ano;
    }
}
