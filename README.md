# SILT - Sistema Integrado de Logística e Tesouraria

![Java](https://img.shields.io/badge/Java-21-blue)
![Swing](https://img.shields.io/badge/UI-Java%20Swing-orange)
![MySQL](https://img.shields.io/badge/Database-MySQL-blue)
![Architecture](https://img.shields.io/badge/Architecture-MVC%20%2B%20DAO-green)

## Visão Geral

**SILT** é um sistema desktop desenvolvido em **Java 21**, com interface gráfica **Java Swing** e base de dados **MySQL**, criado para apoiar a gestão integrada de **logística** e **tesouraria** em contexto académico.

O sistema permite controlar produtos, fornecedores, clientes/departamentos, entradas e saídas de stock, receitas, despesas, saldo financeiro, relatórios e dashboard com indicadores. A solução foi desenhada como MVP académico, mantendo escopo controlado, estrutura profissional e separação clara entre interface, regras de negócio e persistência.

## Problemas que Resolve

- Falta de controlo organizado de produtos e stock.
- Registo manual de entradas e saídas de materiais.
- Risco de stock negativo ou inconsistências de inventário.
- Falta de relação entre compras, vendas/requisições e tesouraria.
- Dificuldade em consultar receitas, despesas e saldo.
- Ausência de relatórios operacionais e financeiros básicos.
- Necessidade de um sistema académico demonstrável, documentado e funcional.

## Funcionalidades

- **Autenticação de Utilizadores** com perfis: Administrador, Operador de Logística e Tesoureiro.
- **Gestão de Produtos** com cadastro, pesquisa, atualização, inativação e stock mínimo.
- **Gestão de Fornecedores** para apoiar entradas de stock.
- **Gestão de Clientes/Departamentos** para apoiar saídas de stock e recebimentos.
- **Movimentos de Stock** com entrada, saída e ajuste.
- **Validação de Stock** impedindo saída com quantidade insuficiente.
- **Tesouraria** com receitas, despesas, formas de pagamento e saldo.
- **Integração Logística-Financeira**: entradas podem gerar despesas e saídas podem gerar receitas.
- **Transações SQL** com commit e rollback nas operações integradas.
- **Dashboard** com indicadores logísticos e financeiros.
- **Relatórios** de produtos, stock baixo, fornecedores, clientes/departamentos, movimentos de stock, receitas, despesas e financeiro geral.
- **Permissões por Perfil** para restringir acesso aos módulos.

## Arquitetura

O projeto segue uma arquitetura em camadas baseada em **MVC + DAO**.

```text
View -> Service -> DAO -> Database
       Model / Util
```

### Responsabilidades

| Camada | Responsabilidade |
|---|---|
| `view` | Telas Java Swing e eventos da interface |
| `service` | Regras de negócio, validações, transações e cálculos |
| `dao` | Acesso a dados via JDBC/MySQL |
| `model` | Entidades do domínio |
| `database` | Fábrica de conexões JDBC |
| `util` | Sessão e permissões |
| `controller` | Reservado para evoluções futuras |

## Estrutura do Projeto

```text
SILT_Projeto_Completo/
├── database/
│   └── silt_db.sql
├── docs/
│   └── ESTRUTURA_PROJETO.txt
├── src/main/java/silt/
│   ├── main/
│   │   └── Main.java
│   ├── database/
│   │   └── ConnectionFactory.java
│   ├── model/
│   ├── dao/
│   ├── service/
│   ├── view/
│   ├── util/
│   └── controller/
├── pom.xml
├── README.md
└── .gitignore
```

## Executando o Projeto

### 1. Pré-requisitos

- Java JDK 21 LTS.
- MySQL Server.
- MySQL Workbench.
- NetBeans ou IntelliJ IDEA.
- Maven, caso use execução via terminal.

### 2. Clonando ou abrindo o projeto

```sh
git clone <url-do-repositorio>
cd SILT_Projeto_Completo
```

Se não estiver em Git, abra a pasta diretamente no NetBeans ou IntelliJ.

### 3. Criando a base de dados

Abra o **MySQL Workbench** e execute o script:

```text
database/silt_db.sql
```

O script cria:

- base `silt_db`
- tabelas
- chaves estrangeiras
- utilizadores de teste
- categorias financeiras
- produtos, fornecedores e clientes/departamentos iniciais

### 4. Configurando a conexão

Abra:

```text
src/main/java/silt/database/ConnectionFactory.java
```

Ajuste as credenciais do MySQL:

```java
private static final String URL = "jdbc:mysql://localhost:3306/silt_db";
private static final String USER = "root";
private static final String PASSWORD = "";
```

Se o MySQL tiver senha:

```java
private static final String PASSWORD = "sua_senha";
```

### 5. Executando no NetBeans

1. Abrir o NetBeans.
2. Selecionar **Open Project**.
3. Escolher a pasta `SILT_Projeto_Completo`.
4. Aguardar o carregamento das dependências Maven.
5. Executar a classe:

```text
src/main/java/silt/main/Main.java
```

### 6. Executando no IntelliJ IDEA

1. Abrir o IntelliJ IDEA.
2. Selecionar **Open**.
3. Escolher a pasta `SILT_Projeto_Completo`.
4. Confirmar importação Maven.
5. Executar `silt.main.Main`.

### 7. Executando via terminal

```sh
mvn clean compile
mvn exec:java
```

## Credenciais de Teste

| Perfil | Utilizador | Senha | Acesso |
|---|---|---|---|
| Administrador | `admin` | `admin123` | Todos os módulos |
| Operador Logístico | `logistica` | `12345` | Logística e relatórios |
| Tesoureiro | `tesouraria` | `12345` | Tesouraria e relatórios |

## Regras de Negócio

### Produtos

- Código deve ser único.
- Nome é obrigatório.
- Stock, stock mínimo e preço não podem ser negativos.
- Produto inativo não deve ser usado em novos movimentos.

### Stock

- Entrada aumenta o stock.
- Saída reduz o stock.
- Ajuste define a quantidade final.
- Saída não pode deixar stock negativo.
- Entrada exige fornecedor.
- Saída exige cliente/departamento.

### Tesouraria

- Receita aumenta o saldo.
- Despesa reduz o saldo.
- Valor deve ser maior que zero.
- Saldo = total de receitas - total de despesas.

### Integração

- Entrada de stock pode gerar despesa automática.
- Saída de stock pode gerar receita automática.
- Ajuste não gera financeiro automático.
- Operações integradas usam transação SQL.

## Tecnologias Utilizadas

### Backend/Desktop

- Java 21 LTS
- Java Swing
- JDBC
- MySQL Connector/J
- Maven

### Base de Dados

- MySQL
- MySQL Workbench

### Arquitetura e Organização

- MVC + DAO
- Camada Service
- Models de domínio
- Transações SQL

## Links Úteis

- [Java](https://www.oracle.com/java/)
- [OpenJDK](https://openjdk.org/)
- [NetBeans](https://netbeans.apache.org/)
- [IntelliJ IDEA](https://www.jetbrains.com/idea/)
- [MySQL](https://www.mysql.com/)
- [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/)
- [Maven](https://maven.apache.org/)

## Roteiro de Demonstração

1. Login como administrador.
2. Mostrar dashboard e indicadores.
3. Cadastrar produto.
4. Cadastrar fornecedor.
5. Cadastrar cliente/departamento.
6. Registar entrada de stock com financeiro automático.
7. Registar saída de stock com financeiro automático.
8. Mostrar tesouraria e saldo.
9. Gerar relatório financeiro geral.
10. Demonstrar permissões com utilizadores `logistica` e `tesouraria`.

## Melhorias Futuras

- Criptografia de senha com BCrypt.
- Exportação de relatórios para PDF/Excel.
- Filtros por intervalo de datas.
- Auditoria detalhada de ações.
- Backup automático da base de dados.
- Interface visual mais moderna.
- Gestão avançada de permissões.
- Versão web/mobile.

## Contribuição

1. Faça um fork do repositório.
2. Crie uma branch: `git checkout -b minha-feature`.
3. Commit suas alterações: `git commit -m "Minha nova feature"`.
4. Abra um pull request.

---

Desenvolvido para fins académicos como projeto de Sistema Integrado de Logística e Tesouraria.
