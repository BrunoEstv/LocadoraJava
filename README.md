# 📀 LocadoraJava
Sistema simples de **locadora de veículos em Java**, desenvolvido para estudo de **orientação a objetos, herança, polimorfismo e persistência básica em arquivos**.

## 📌 Visão Geral
Este projeto implementa um sistema interativo em console para gerenciar uma pequena locadora.  
Permite **cadastrar clientes e veículos**, **realizar locações** e **persistir dados** em arquivos `.txt`.

### 🧩 Principais conceitos abordados:
- Orientação a Objetos  
- Herança (Carro, Moto e Caminhão herdam de Veiculo)  
- Polimorfismo (cálculo de preço variando por tipo de veículo)  
- Persistência simples de dados em arquivos  
- Menu interativo com `Scanner`

---

# 📂 Estrutura Principal de Arquivos

| Arquivo | Função |
|--------|--------|
| **SistemaLocadora.java** | Menu interativo, controle principal e persistência |
| **Veiculo.java** | Classe abstrata base |
| **Carro.java, Moto.java, Caminhao.java** | Subclasses de veículo com preços próprios |
| **Cliente.java** | Cadastro de cliente |
| **Locacao.java** | Representa uma locação (cliente + veículo + período) |
| **Periodo.java** | Enum: HORA ou DIARIA |

---

# 🚀 Como Executar (Windows PowerShell)

### 1️⃣ Compile os arquivos (necessário somente na primeira vez ou após alterações):

```powershell
cd 'C:\Users\bruno\OneDrive\Documentos\PROJETOS\LocadoraJava'
& 'C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot\bin\javac.exe' *.java
````

### 2️⃣ Execute o sistema:

```powershell
& 'C:\Program Files\Eclipse Adoptium\jdk-21.0.9.10-hotspot\bin\java.exe' SistemaLocadora
```

### 3️⃣ Persistência

Ao encerrar pelo menu, os arquivos **clientes.txt** e **veiculos.txt** são criados/atualizados automaticamente no mesmo diretório.

---

# 📜 Manual de Uso (Menu)

Ao iniciar, o sistema exibe o menu:

### **1 — Cadastrar veículo**

* Escolha o tipo:
  `1 = Carro`, `2 = Moto`, `3 = Caminhão`
* Informe: **Modelo**, **Placa**, **Ano**
* Salvo imediatamente em `veiculos.txt`.

### **2 — Cadastrar cliente**

* Informe **Nome** e **CPF**
* Salvo imediatamente em `clientes.txt`.

### **3 — Listar clientes**

* Lista todos os clientes com seus índices (usados para escolher ao alugar).

### **4 — Listar veículos**

* Lista todos os veículos com seus índices.

### **5 — Realizar locação**

Processo guiado:

1. Escolher cliente
2. Escolher veículo
3. Tipo de locação (hora ou diária)
4. Informar quantidade
5. O sistema calcula e exibe o total

> As locações **não são persistidas** — só existem durante a execução atual.

### **6 — Listar locações**

Mostra as locações realizadas na sessão atual.

### **7 — Sair**

* Salva novamente clientes e veículos
* Encerra o programa

---

# 🧪 Exemplo de Sessão (Simulada)

```
1 → Cadastrar veículo
Tipo: 1
Modelo: Gol
Placa: DEF-0001
Ano: 2010

2 → Cadastrar cliente
Nome: Maria
CPF: 333.333.333-33

3 → Listar clientes
0 - Maria (CPF: 333.333.333-33)

4 → Listar veículos
0 - Carro: Gol - Placa: DEF-0001 - Ano: 2010

5 → Realizar locação
Cliente: 0
Veículo: 0
Tipo: 1 (hora)
Horas: 3

Resultado:
3 horas × R$20 = R$60 (Carro)
```

---

# 🧠 Explicação do Código

## 🏗️ Visão Geral de Design

O sistema usa conceitos fundamentais de OOP:

### ✔ Herança

* `Veiculo` é a classe **pai**
* `Carro`, `Moto` e `Caminhao` são **subclasses**

### ✔ Polimorfismo

Cada veículo implementa seu próprio cálculo de preço.
A classe `Locacao` apenas chama:

```java
veiculo.calcularPreco(quantidade, periodo);
```

E o Java executa a versão correta da subclasse.

---

# 🔍 Arquivos Importantes

## **Veiculo.java**

* Classe abstrata
* Atributos comuns: modelo, placa, ano
* Método abstrato:

```java
public abstract double calcularPreco(int quantidade, Periodo periodo);
```

* `toString()` básico

---

## **Carro.java, Moto.java, Caminhao.java**

* Definem valores próprios (`VALOR_HORA`, `VALOR_DIARIA`)
* Implementam `calcularPreco` para hora e diária
* `toString()` específico

---

## **Cliente.java**

Classe simples com `nome` e `cpf`.

---

## **Locacao.java**

* Combina cliente + veículo + período + quantidade
* `calcularTotal()` usa polimorfismo
* `toString()` apresenta o resumo

---

## **Periodo.java**

Enum simples:

```java
HORA, DIARIA
```

---

## **SistemaLocadora.java**

Responsável por:

* Menu e interação com o usuário
* Listas em memória:

  * `ArrayList<Veiculo>`
  * `ArrayList<Cliente>`
  * `ArrayList<Locacao>`
* Persistência:

  * `clientes.txt` → nome|cpf
  * `veiculos.txt` → tipo|modelo|placa|ano

Métodos principais:

* `cadastrarVeiculo()`
* `cadastrarCliente()`
* `realizarLocacao()`
* `listarClientes()`
* `listarVeiculos()`
* `listarLocacoes()`

---

# 🔧 Alterando Preços e Regras

Para ajustar valores, edite:

* **Carro.java**
* **Moto.java**
* **Caminhao.java**

Modifique:

```java
VALOR_HORA
VALOR_DIARIA
```

Para regras avançadas (ex.: descontos), altere `calcularPreco()`.

---

# 📈 Possíveis Melhorias

* ✔ Validação mais robusta de entrada
* ✔ Persistir locações
* ✔ Migrar arquivos para JSON
* ✔ Criar classe utilitária de persistência
* ✔ Criar testes unitários (JUnit)

---

# 📝 Licença

Este repositório não possui uma licença definida.
Recomenda-se adicionar uma (MIT, Apache 2.0, GPL, etc.).
