# LocadoraJava

Sistema simples de locadora de veículos em Java — projeto acadêmico focado em herança e polimorfismo.

## Visão geral

Este projeto implementa um sistema interativo em console para gerenciar uma locadora de veículos. Ele foi construído para praticar conceitos de orientação a objetos como herança e polimorfismo e inclui persistência simples em arquivos.

### Conceitos abordados
- Orientação a objetos (OOP)
- Herança (ex.: `Veiculo` é a classe base; `Carro`, `Moto`, `Caminhao` são subclasses)
- Polimorfismo (todos os veículos implementam `calcularPreco(...)` de maneira diferente)
- Persistência básica em arquivos (salva clientes e veículos)
- Uso de menu interativo via terminal

## Estrutura do projeto

- `Veiculo.java` — classe base abstrata com atributos comuns e método abstrato `calcularPreco`.
- `Carro.java` — subclasse de `Veiculo` com taxa por hora e por diária.
- `Moto.java` — subclasse de `Veiculo` com taxa por hora e por diária.
- `Caminhao.java` — subclasse de `Veiculo` com taxa por hora e por diária.
- `Cliente.java` — representa o cliente (nome, CPF).
- `Locacao.java` — representa a locação (cliente, veículo, quantidade, período).
- `Periodo.java` — enum com `HORA` e `DIARIA`.
- `SistemaLocadora.java` — aplica o menu interativo e inclui persistência.

## Pré-requisitos

- JDK 17 ou superior (testado com JDK 21)
- Git (opcional)

## Compilar

1. Abra o PowerShell e navegue até a pasta do projeto:
```powershell
cd 'C:\Users\bruno\OneDrive\Documentos\PROJETOS\LocadoraJava'
```
2. Compile todos os arquivos Java:
```powershell
& 'C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot\bin\javac.exe' *.java
```

## Executar

```powershell
& 'C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot\bin\java.exe' SistemaLocadora
```

## Como usar (menu)

Ao executar, você verá o menu com opções numeradas:
1. Cadastrar veículo (Carro/Moto/Caminhão)
2. Cadastrar cliente
3. Listar clientes
4. Listar veículos
5. Realizar locação (escolha cliente e veículo por índice, escolha por hora ou diária)
6. Listar locações
7. Sair (salva clientes e veículos)

- Ao cadastrar um veículo, informe: tipo, modelo, placa, ano.
- Ao cadastrar um cliente, informe: nome e CPF.
- Ao realizar locação, informe índices e se é por hora ou diária (e a quantidade).

## Persistência

- `clientes.txt` (formato: `nome|cpf`)
- `veiculos.txt` (formato: `tipo|modelo|placa|ano`)

Observação: as locações não são persistidas atualmente.

## Alterar tarifas

Edite as constantes `VALOR_HORA` e `VALOR_DIARIA` nas classes `Carro.java`, `Moto.java` e `Caminhao.java`.

## Sugestões de melhorias

- Validar entradas do usuário para evitar erros de tipo ou índices inválidos.
- Persistir as `Locacao` em arquivo para histórico.
- Substituir persistência por JSON (Gson / Jackson) ou usar banco como SQLite.
- Adicionar testes unitários (JUnit) para validar regras de negócio.
- Refatorar persistência para uma classe utilitária separada.

## Exemplo de `.gitignore` sugerido
```
# Arquivos compilados
*.class

# Persistência local
clientes.txt
veiculos.txt

# Configurações locais
.idea/
.vscode/
*.iml
```

## Licença

Projeto de exemplo para estudo — sem licença definida. Se publicar, escolha uma licença apropriada (ex.: MIT).

---

Se desejar, posso:
- Adicionar o `.gitignore` automaticamente e comitar as mudanças.
- Comitar este `README.md` e empurrar para o remoto (GitHub).
- Gerar um `config.json` para configurar tarifas dynamicamente.
- Implementar validação e persistência de `Locacao`.

Diga qual ação você prefere que eu faça a seguir.