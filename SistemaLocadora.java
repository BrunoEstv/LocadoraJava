import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

// Esta é a classe principal, onde o programa é executado.
// Contém o menu e a lógica do sistema.
public class SistemaLocadora {

    // Listas que armazenam tudo no sistema
    static ArrayList<Veiculo> veiculos = new ArrayList<>();
    static ArrayList<Cliente> clientes = new ArrayList<>();
    static ArrayList<Locacao> locacoes = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        // Carregar dados persistidos (se existirem)
        carregarClientes();
        carregarVeiculos();
        int opcao;

        do {
            System.out.println("\n=== SISTEMA DE LOCAÇÃO ===");
            System.out.println("1 - Cadastrar veículo");
            System.out.println("2 - Cadastrar cliente");
            System.out.println("3 - Listar clientes");
            System.out.println("4 - Listar veículos");
            System.out.println("5 - Realizar locação");
            System.out.println("6 - Listar locações");
            System.out.println("7 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = sc.nextInt();
            sc.nextLine(); // limpar o buffer

            switch (opcao) {
                case 1:
                    cadastrarVeiculo(sc);
                    break;
                case 2:
                    cadastrarCliente(sc);
                    break;
                case 3:
                    listarClientes();
                    break;
                case 4:
                    listarVeiculos();
                    break;
                case 5:
                    realizarLocacao(sc);
                    break;
                case 6:
                    listarLocacoes();
                    break;
                case 7:
                    // Antes de sair, salvar dados
                    salvarClientes();
                    salvarVeiculos();
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 7);

        sc.close();
    }

    // CADASTRAR VEÍCULO
    public static void cadastrarVeiculo(Scanner sc) {
        System.out.println("\n=== CADASTRO DE VEÍCULO ===");
        System.out.println("1 - Carro");
        System.out.println("2 - Moto");
        System.out.println("3 - Caminhão");
        System.out.print("Escolha o tipo: ");
        int tipo = sc.nextInt();
        sc.nextLine();

        System.out.print("Modelo: ");
        String modelo = sc.nextLine();

        System.out.print("Placa: ");
        String placa = sc.nextLine();

        System.out.print("Ano: ");
        int ano = sc.nextInt();

        Veiculo v = null;

        // Aqui entra o polimorfismo: criamos um objeto de uma classe filha
        switch (tipo) {
            case 1:
                v = new Carro(modelo, placa, ano);
                break;
            case 2:
                v = new Moto(modelo, placa, ano);
                break;
            case 3:
                v = new Caminhao(modelo, placa, ano);
                break;
            default:
                System.out.println("Tipo inválido!");
                return;
        }

        veiculos.add(v);
        System.out.println("Veículo cadastrado com sucesso!");
        salvarVeiculos();
    }

    // CADASTRAR CLIENTE
    public static void cadastrarCliente(Scanner sc) {
        System.out.println("\n=== CADASTRO DE CLIENTE ===");

        System.out.print("Nome: ");
        String nome = sc.nextLine();

        System.out.print("CPF: ");
        String cpf = sc.nextLine();

        clientes.add(new Cliente(nome, cpf));

        System.out.println("Cliente cadastrado com sucesso!");
        salvarClientes();
    }

    // ---------- Persistência simples em arquivos (formato pipe-delimited) ----------

    /**
     * Salva clientes em `clientes.txt` com formato: nome|cpf
     */
    public static void salvarClientes() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("clientes.txt"))) {
            for (Cliente c : clientes) {
                pw.println(c.nome + "|" + c.cpf);
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar clientes: " + e.getMessage());
        }
    }

    /**
     * Carrega clientes de `clientes.txt` se o arquivo existir.
     */
    public static void carregarClientes() {
        File f = new File("clientes.txt");
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|", -1);
                if (parts.length >= 2) {
                    clientes.add(new Cliente(parts[0], parts[1]));
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao carregar clientes: " + e.getMessage());
        }
    }

    /**
     * Salva veículos em `veiculos.txt` com formato: tipo|modelo|placa|ano
     */
    public static void salvarVeiculos() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("veiculos.txt"))) {
            for (Veiculo v : veiculos) {
                String tipo = v.getClass().getSimpleName();
                pw.println(tipo + "|" + v.modelo + "|" + v.placa + "|" + v.ano);
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar veículos: " + e.getMessage());
        }
    }

    /**
     * Carrega veículos de `veiculos.txt` se o arquivo existir.
     */
    public static void carregarVeiculos() {
        File f = new File("veiculos.txt");
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|", -1);
                if (parts.length >= 4) {
                    String tipo = parts[0];
                    String modelo = parts[1];
                    String placa = parts[2];
                    int ano = Integer.parseInt(parts[3]);
                    switch (tipo) {
                        case "Carro":
                            veiculos.add(new Carro(modelo, placa, ano));
                            break;
                        case "Moto":
                            veiculos.add(new Moto(modelo, placa, ano));
                            break;
                        case "Caminhao":
                        case "Caminhão":
                            veiculos.add(new Caminhao(modelo, placa, ano));
                            break;
                        default:
                            // ignora tipos desconhecidos
                    }
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Erro ao carregar veículos: " + e.getMessage());
        }
    }

    // LISTAR CLIENTES
    public static void listarClientes() {
        System.out.println("\n=== LISTA DE CLIENTES ===");

        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado!");
            return;
        }

        for (int i = 0; i < clientes.size(); i++) {
            System.out.println(i + " - " + clientes.get(i));
        }
    }

    // LISTAR VEÍCULOS
    public static void listarVeiculos() {
        System.out.println("\n=== LISTA DE VEÍCULOS ===");

        if (veiculos.isEmpty()) {
            System.out.println("Nenhum veículo cadastrado!");
            return;
        }

        for (int i = 0; i < veiculos.size(); i++) {
            System.out.println(i + " - " + veiculos.get(i));
        }
    }

    // REALIZAR LOCAÇÃO
    public static void realizarLocacao(Scanner sc) {
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado!");
            return;
        }
        if (veiculos.isEmpty()) {
            System.out.println("Nenhum veículo cadastrado!");
            return;
        }

        System.out.println("\n=== REALIZAR LOCAÇÃO ===");

        // Escolher cliente
        System.out.println("Clientes:");
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println(i + " - " + clientes.get(i));
        }
        System.out.print("Escolha o cliente: ");
        int cliIndex = sc.nextInt();

        // Escolher veículo
        System.out.println("\nVeículos:");
        for (int i = 0; i < veiculos.size(); i++) {
            System.out.println(i + " - " + veiculos.get(i));
        }
        System.out.print("Escolha o veículo: ");
        int veiIndex = sc.nextInt();

        // Informar horas
        System.out.print("Horas alugadas: ");
        System.out.println("Escolha o tipo de locação: 1 - Por hora, 2 - Por diária");
        int tipoPeriodo = sc.nextInt();
        int quantidade = 0;
        Periodo periodo = Periodo.HORA;

        if (tipoPeriodo == 1) {
            System.out.print("Horas alugadas: ");
            quantidade = sc.nextInt();
            periodo = Periodo.HORA;
        } else if (tipoPeriodo == 2) {
            System.out.print("Diárias alugadas: ");
            quantidade = sc.nextInt();
            periodo = Periodo.DIARIA;
        } else {
            System.out.println("Opção de período inválida!");
            return;
        }

        // Criar locação
        Locacao loc = new Locacao(clientes.get(cliIndex), veiculos.get(veiIndex), quantidade, periodo);
        locacoes.add(loc);

        System.out.println("\nLocação realizada com sucesso!");
        System.out.println(loc);
    }

    // LISTAR LOCAÇÕES
    public static void listarLocacoes() {
        System.out.println("\n=== LISTA DE LOCAÇÕES ===");

        if (locacoes.isEmpty()) {
            System.out.println("Nenhuma locação realizada!");
            return;
        }

        for (Locacao loc : locacoes) {
            System.out.println("------------------------------------");
            System.out.println(loc);
        }
    }
}
