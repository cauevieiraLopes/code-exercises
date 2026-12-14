# User Validation — Validação de Usuários

![Java](https://img.shields.io/badge/Java-11%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Paradigma](https://img.shields.io/badge/Paradigma-POO-007396?style=for-the-badge)
![Architecture](https://img.shields.io/badge/Architecture-Layered-6A5ACD?style=for-the-badge)
![Design Pattern](https://img.shields.io/badge/Design%20Pattern-Chain%20of%20Responsibility-9370DB?style=for-the-badge)
![Dependency Injection](https://img.shields.io/badge/Dependency%20Injection-Constructor-2E8B57?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-In%20Development-yellow?style=for-the-badge)

## Sobre o projeto

O **User Validation** é uma aplicação desenvolvida em Java com o objetivo de realizar o cadastro e a validação de usuários por meio de uma interface interativa no terminal.

O projeto foi desenvolvido como exercício prático de Programação Orientada a Objetos e padrões de projeto, explorando principalmente o padrão **Chain of Responsibility**, utilizado para organizar e executar uma sequência de validações independentes.

A aplicação verifica informações como nome, endereço de e-mail e senha antes de confirmar a criação de uma conta.

Além disso, sua arquitetura utiliza separação de responsabilidades e injeção de dependência por construtor, buscando manter o código organizado, modular e preparado para futuras evoluções.

## Funcionalidades

- **Cadastro de usuários:** coleta nome, e-mail e senha por meio do terminal.
- **Validação de nome:** verifica se o campo foi preenchido corretamente.
- **Validação de e-mail:** verifica o formato do endereço e restringe o domínio a `gmail.com`.
- **Validação de senha:** verifica se a senha possui pelo menos oito caracteres.
- **Cadeia de validação:** executa os validadores sequencialmente, interrompendo o processo na primeira falha.
- **Resultado do cadastro:** informa se as informações fornecidas atendem às regras estabelecidas.
- **Confirmação de usuário:** solicita e compara e-mail e senha para confirmar as credenciais informadas.

## Tecnologias e conceitos utilizados

### Linguagem e ferramentas

![Java](https://img.shields.io/badge/Java-Programming-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Scanner](https://img.shields.io/badge/Java-Scanner-007396?style=flat-square&logo=openjdk&logoColor=white)
![Regex](https://img.shields.io/badge/Java-Regular%20Expressions-6A5ACD?style=flat-square)

- **Java:** linguagem utilizada no desenvolvimento da aplicação.
- **Scanner:** recebe as informações fornecidas pelo usuário no terminal.
- **Expressões regulares (Regex):** verifica o formato do endereço de e-mail.
- **String:** realiza operações de tratamento e comparação de textos.

### Programação Orientada a Objetos

![POO](https://img.shields.io/badge/POO-Object%20Oriented%20Programming-007396?style=flat-square)
![Encapsulamento](https://img.shields.io/badge/POO-Encapsulation-4682B4?style=flat-square)
![Herança](https://img.shields.io/badge/POO-Inheritance-9370DB?style=flat-square)
![Polimorfismo](https://img.shields.io/badge/POO-Polymorphism-2E8B57?style=flat-square)

- **Encapsulamento:** utilização de atributos privados e métodos de acesso na classe `User`.
- **Herança:** utilização de uma classe abstrata `Validator` como base para os validadores específicos.
- **Abstração:** definição de contratos e comportamentos por meio de interfaces e classes abstratas.
- **Polimorfismo:** execução de diferentes implementações de validação por meio de uma estrutura comum.
- **Separação de responsabilidades:** divisão das operações entre as camadas do projeto.

### Padrões de projeto

| Padrão / Conceito | Aplicação no projeto |
|---|---|
| **Chain of Responsibility** | Organiza os validadores em uma sequência, permitindo que cada um execute sua regra e encaminhe a validação ao próximo elemento. |
| **Dependency Injection** | Fornece a dependência `UserView` ao `ServiceUser` por meio do construtor. |
| **Constructor Injection** | Forma de injeção de dependência utilizada para inicializar o serviço com sua dependência. |

### Métodos e recursos utilizados

| Recurso | Finalidade |
|---|---|
| `isBlank()` | Verifica se uma string está vazia ou contém somente espaços em branco. |
| `matches()` | Verifica se uma string corresponde a uma expressão regular. |
| `length()` | Retorna a quantidade de caracteres de uma string. |
| `trim()` | Remove espaços em branco das extremidades. |
| `replaceAll()` | Substitui ocorrências que correspondem a uma expressão regular. |
| `toUpperCase()` | Converte caracteres para letras maiúsculas. |
| `toLowerCase()` | Converte caracteres para letras minúsculas. |
| `equals()` | Compara o conteúdo de duas strings. |

## Arquitetura do projeto

O projeto utiliza uma arquitetura organizada em camadas, separando a inicialização, representação dos dados, regras de negócio, validações e interação com o usuário.

![Controller](https://img.shields.io/badge/Layer-Controller-007396?style=flat-square)
![Model](https://img.shields.io/badge/Layer-Model-2E8B57?style=flat-square)
![Services](https://img.shields.io/badge/Layer-Services-9370DB?style=flat-square)
![Validation](https://img.shields.io/badge/Layer-Validation-DAA520?style=flat-square)
![View](https://img.shields.io/badge/Layer-View-6A5ACD?style=flat-square)

```text
src/
└── br/
    └── com/
        └── uservalidation/
            ├── controller/
            │   └── Main.java
            │
            ├── model/
            │   └── User.java
            │
            ├── services/
            │   └── ServiceUser.java
            │
            ├── validation/
            │   ├── Validation.java
            │   ├── Validator.java
            │   ├── NameValidation.java
            │   ├── EmailValidation.java
            │   └── PasswordValidation.java
            │
            └── view/
                └── UserView.java
```

### Responsabilidades das camadas

**Controller — `Main.java`**

Responsável por inicializar os componentes da aplicação, estabelecer as dependências e iniciar o fluxo de execução.

**Model — `User.java`**

Representa a entidade usuário, armazenando nome, e-mail e senha por meio de atributos privados e disponibilizando métodos de acesso.

**Services — `ServiceUser.java`**

Concentra o fluxo de criação e validação do usuário. Também organiza a sequência dos validadores e encaminha o resultado para a camada de visualização.

**Validation — Regras de validação**

Responsável por verificar os dados fornecidos pelo usuário.

- `Validation.java`: define um contrato para operações de validação de entradas.
- `Validator.java`: classe abstrata que estabelece a estrutura da cadeia de validadores.
- `NameValidation.java`: verifica se o nome foi preenchido.
- `EmailValidation.java`: verifica o formato e o domínio do e-mail.
- `PasswordValidation.java`: verifica se a senha atende ao comprimento mínimo estabelecido.

**View — `UserView.java`**

Responsável pela interação com o usuário, incluindo leitura das informações, apresentação de mensagens e confirmação das credenciais.

## Pré-requisitos

![Java](https://img.shields.io/badge/JDK-11%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Terminal](https://img.shields.io/badge/Interface-CLI-555555?style=for-the-badge)
![Git](https://img.shields.io/badge/Git-Version%20Control-F05032?style=for-the-badge&logo=git&logoColor=white)

Para executar o projeto, você precisará de:

- **JDK 11 ou superior:** para compilar e executar a aplicação.
- **Terminal ou IDE:** ambiente para execução do programa.
- **Git:** necessário apenas para clonar o repositório.

## Instalação e execução

### 1. Clone o repositório

Substitua `SEU_USUARIO` pelo nome de usuário do GitHub e `NOME_DO_REPOSITORIO` pelo nome do repositório.

```bash
git clone https://github.com/SEU_USUARIO/NOME_DO_REPOSITORIO.git
```

### 2. Acesse a pasta do projeto

```bash
cd NOME_DO_REPOSITORIO
```

### 3. Compile os arquivos

Considerando a estrutura de diretórios apresentada anteriormente:

```bash
javac -d out src/br/com/uservalidation/model/User.java src/br/com/uservalidation/validation/Validation.java src/br/com/uservalidation/validation/Validator.java src/br/com/uservalidation/validation/NameValidation.java src/br/com/uservalidation/validation/EmailValidation.java src/br/com/uservalidation/validation/PasswordValidation.java src/br/com/uservalidation/view/UserView.java src/br/com/uservalidation/services/ServiceUser.java src/br/com/uservalidation/controller/Main.java
```

### 4. Execute a aplicação

```bash
java -cp out br.com.uservalidation.controller.Main
```

## Exemplo de utilização

Ao iniciar a aplicação, o usuário encontra a interface de cadastro:

```text
===== CRIAÇÃO DE USUÁRIO

Nome: Cauê Vieira
E-mail: caue@gmail.com
Senha: java12345
```

Se todas as validações forem aprovadas:

```text
===== Conta criada com sucesso! =====

E-mail:
Senha:

Informações da conta
Nome: CAUÊ VIEIRA
E-mail: caue@gmail.com
Senha: java12345
```

Caso alguma informação não atenda às regras estabelecidas:

```text
===== Ocorreu um erro na criação da conta! =====
```

Os exemplos são ilustrativos e demonstram o fluxo previsto pela implementação atual.

## Testes e validação

![Tests](https://img.shields.io/badge/Tests-Manual-6A5ACD?style=for-the-badge)
![JUnit](https://img.shields.io/badge/Automated%20Tests-Planned-25A162?style=for-the-badge&logo=junit5&logoColor=white)

O projeto pode ser validado inicialmente por meio de testes manuais no terminal.

### Cenários de teste

**Validação de nome**

- [ ] Informar um nome válido.
- [ ] Informar um nome vazio.
- [ ] Informar somente espaços em branco.

**Validação de e-mail**

- [ ] Informar um endereço Gmail válido.
- [ ] Informar um e-mail sem o caractere `@`.
- [ ] Informar um e-mail sem domínio.
- [ ] Informar um endereço de outro domínio, como `outlook.com`.
- [ ] Informar um campo vazio.

**Validação de senha**

- [ ] Informar uma senha com oito caracteres ou mais.
- [ ] Informar uma senha com menos de oito caracteres.
- [ ] Informar uma senha vazia.
- [ ] Informar uma senha contendo somente espaços.

**Cadeia de validação**

- [ ] Verificar se todos os validadores são executados quando os dados são válidos.
- [ ] Verificar se a cadeia é interrompida quando o nome é inválido.
- [ ] Verificar se a cadeia é interrompida quando o e-mail é inválido.
- [ ] Verificar se a cadeia é interrompida quando a senha é inválida.

**Confirmação de usuário**

- [ ] Informar credenciais corretas.
- [ ] Informar um e-mail incorreto.
- [ ] Informar uma senha incorreta.
- [ ] Realizar várias tentativas de autenticação.

A implementação de testes automatizados com JUnit pode ser considerada em uma evolução futura.

## Roadmap

![Roadmap](https://img.shields.io/badge/Roadmap-Project%20Evolution-0078D4?style=for-the-badge)

- [ ] Melhorar o tratamento de entradas inválidas.
- [ ] Substituir a recursividade da confirmação de usuário por uma estrutura de repetição.
- [ ] Aprimorar a abstração das interfaces de validação.
- [ ] Implementar testes automatizados com JUnit.
- [ ] Tornar a entidade `User` imutável, quando apropriado.
- [ ] Implementar armazenamento persistente de usuários.
- [ ] Aprimorar a segurança no tratamento e armazenamento de senhas.
- [ ] Expandir as regras de validação de e-mail e senha.
- [ ] Avaliar a utilização de outros padrões de projeto conforme as necessidades da aplicação.

## Objetivo de aprendizagem

O User Validation foi desenvolvido para consolidar conhecimentos de Programação Orientada a Objetos e introduzir a aplicação prática de padrões de projeto em Java.

Durante o desenvolvimento, foram explorados conceitos como encapsulamento, herança, abstração, polimorfismo, injeção de dependência e organização em camadas.

O principal aprendizado foi a implementação do padrão **Chain of Responsibility**, permitindo estruturar diferentes regras de validação em uma sequência independente e extensível.

O projeto também contribuiu para compreender como componentes distintos podem colaborar sem concentrar todas as responsabilidades em uma única classe.

## Licença

Este projeto está previsto para ser distribuído sob a licença MIT.

A licença deverá ser formalizada por meio de um arquivo `LICENSE` na raiz do repositório.

## Autor

**Cauê Vieira Lopes**

[![GitHub](https://img.shields.io/badge/GitHub-Perfil-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/cauevieiraLopes)


---

![Java](https://img.shields.io/badge/Developed%20with-Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Learning](https://img.shields.io/badge/Focus-Design%20Patterns-9370DB?style=flat-square)
