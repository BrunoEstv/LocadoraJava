/**
 * Representa um cliente da locadora.
 */
public class Cliente {

    /** Nome completo do cliente. */
    String nome;

    /** CPF do cliente. */
    String cpf;

    /**
     * Construtor do cliente.
     *
     * @param nome nome completo
     * @param cpf  CPF
     */
    public Cliente(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }

    @Override
    public String toString() {
        return nome + " (CPF: " + cpf + ")";
    }
}
