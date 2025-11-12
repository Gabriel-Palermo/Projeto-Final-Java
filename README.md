# 🧩 Projeto Final Java

## 📘 Descrição Geral

Este projeto foi desenvolvido como parte da disciplina de **Programação Orientada Objetos**.  
O objetivo foi criar um **sistema de gerenciamento de clientes e produtos**, com foco em **boas práticas de programação orientada a objetos (POO)**, **princípios SOLID**, **Object Calisthenics** e **persistência de dados**.

O sistema permite:
- 📋 Cadastrar clientes e produtos.  
- 💾 Salvar e carregar dados automaticamente em **arquivos JSON**.  
- 🧠 Demonstrar aplicação de herança, polimorfismo, abstração e encapsulamento.  

---

## ⚙️ Instruções para Compilar e Executar

### 💻 Requisitos:
- **Java JDK 17+**
- **VS Code** (ou outra IDE compatível)
- **Biblioteca externa:** [Gson](https://github.com/google/gson)

### 📂 Estrutura recomendada de pastas:
Projeto-Final-Java/
├── lib/
│ └── gson.jar
├── src/
│ ├── Main.java
│ ├── Cliente.java
│ ├── Produto.java
│ ├── Pedido.java
│ ├── DataManager.java
│ ├── ...
└── clientes.json / produtos.json (gerados automaticamente)


### 🚀 Como executar:

1. **Baixe o `gson.jar`**
   - [Download direto](https://repo1.maven.org/maven2/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar)
   - Coloque dentro da pasta `lib/`.

2. **Compile o projeto:**
   ```bash
   javac -cp ".;lib/gson.jar" src/*.java

3. **Execute:**
   - java -cp ".;lib/gson.jar;src" Main

### 🧱 Aplicação dos Fundamentos de POO
Conceito	Onde foi aplicado
Classe	Cliente, Produto, Pedido, DataManager e Main representam diferentes entidades e responsabilidades.
Herança	As classes Pessoa → Cliente demonstram especialização e reuso de código.
Polimorfismo	Métodos genéricos e sobrepostos para exibição de dados e manipulação de listas de objetos.
Encapsulamento	Todos os atributos são privados, acessados por getters/setters.
Abstração / Interface	Interfaces ou classes abstratas definem comportamento base de entidades manipuláveis no sistema.

### 🧩 Princípios SOLID Aplicados
Princípio	Aplicação
S — Single Responsibility Principle	Cada classe tem uma única responsabilidade (ex: DataManager apenas gerencia persistência).
O — Open/Closed Principle	O sistema é aberto para extensão (ex: novas entidades), mas fechado para modificação.
L — Liskov Substitution Principle	As subclasses (Cliente) podem substituir suas superclasses (Pessoa) sem quebrar o código.
I — Interface Segregation Principle	Interfaces simples e focadas (se aplicadas) para comportamentos específicos.
D — Dependency Inversion Principle	As classes dependem de abstrações e não de implementações diretas (ex: manipulação via listas genéricas).

### 🧮 Object Calisthenics
Regra	Aplicação
1. Use apenas um nível de indentação por método	Métodos curtos e bem divididos.
2. Não use ELSE	Lógica organizada em retornos antecipados.
3. Encapsule coleções	Manipulação de listas feita dentro de classes.
4. Pequenos objetos, pequenas classes	Cada classe possui responsabilidade clara e única.
5. Mantenha todas as entidades coesas	Nenhuma classe mistura lógica de negócio e persistência.
   
## ⚙️ Outros Detalhes Técnicos

💾 Persistência: Os dados de clientes e produtos são salvos automaticamente em arquivos clientes.json e produtos.json via Gson.
🔄 Concorrência: O acesso aos arquivos é controlado via try-with-resources, garantindo que leituras e gravações não entrem em conflito.
🧠 Tratamento de exceções: Implementado para evitar falhas na leitura e escrita de arquivos.
🧹 Design limpo: Separação clara entre lógica de negócio, dados e apresentação no terminal.

### 👥 Funções dos Integrantes do Grupo
Integrante	Função / Responsabilidade

Gabriel Santos Palermo	💻 Desenvolvimento principal do código (Java + persistência Gson)
Alisson Klem	💻 Desenvolvimento principal do código (Java + persistência Gson)

### 🧠 Tecnologias Utilizadas
☕ Java 17
🧩 Gson (Google)
💻 VS Code
🧰 Paradigma Orientado a Objetos (POO)
🧠 Princípios SOLID e Object Calisthenics

📅 Ano: 2025
🏫 Curso: Engenharia de Software
📍 Faculdade: [Universidade Campo Real - Guarapuava]
