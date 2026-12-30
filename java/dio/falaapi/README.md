# Fala API — Transcrição de Áudio com Inteligência Artificial

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-REST%20API-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Groq](https://img.shields.io/badge/AI-Groq-000000?style=for-the-badge)
![Whisper](https://img.shields.io/badge/Model-Whisper-412991?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Completed-brightgreen?style=for-the-badge)

## Sobre o projeto

O **Fala API** é uma aplicação desenvolvida em Java com Spring Boot que disponibiliza um endpoint REST para transcrição de arquivos de áudio utilizando inteligência artificial.

A aplicação recebe arquivos de áudio por meio de requisições HTTP, realiza validações básicas e encaminha o conteúdo para a API da Groq, utilizando o modelo `whisper-large-v3-turbo`, baseado na tecnologia Whisper.

Após o processamento, a aplicação retorna uma resposta JSON contendo o nome do arquivo, o modelo utilizado e o texto transcrito.

Projeto desenvolvido como atividade final do curso de Spring Boot, oferecido pela **DIO em parceria com o Itaú.**

A aplicação utiliza Spring Boot para disponibilizar uma API REST de transcrição de áudio, integrando-se ao serviço de inteligência artificial da Groq para converter arquivos de áudio em texto.

## Funcionalidades

- **Transcrição de áudio:** envia arquivos para processamento por inteligência artificial.
- **Upload de arquivos:** recebe arquivos por meio de requisições `multipart/form-data`.
- **Suporte a formatos de áudio:** aceita arquivos MP3, WAV, M4A, OGG e WEBM.
- **Seleção de idioma:** permite informar opcionalmente o idioma do áudio.
- **Integração com Groq:** utiliza a API da Groq para acessar o modelo de transcrição Whisper.
- **Validação de arquivos:** verifica se o arquivo foi enviado e se possui uma extensão permitida.
- **Limite de upload:** configura o tamanho máximo de requisição em 25 MB.
- **Tratamento global de exceções:** padroniza respostas para erros de validação, configuração e tamanho de arquivo.
- **Resposta estruturada:** retorna os dados da transcrição em formato JSON.

## Tecnologias e conceitos utilizados

### Linguagem e ferramentas

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-Framework-6DB33F?style=flat-square&logo=springboot&logoColor=white)
![YAML](https://img.shields.io/badge/Configuration-YAML-CB171E?style=flat-square&logo=yaml&logoColor=white)
![REST](https://img.shields.io/badge/Architecture-REST%20API-007396?style=flat-square)

- **Java:** linguagem utilizada para implementar a aplicação.
- **Spring Boot:** framework utilizado para estruturar e executar a API.
- **Spring Web:** disponibiliza recursos para criação de endpoints REST e manipulação de requisições HTTP.
- **RestClient:** realiza a comunicação HTTP com o serviço externo da Groq.
- **MultipartFile:** representa os arquivos recebidos nas requisições.
- **YAML:** organiza as configurações da aplicação.
- **Variáveis de ambiente:** permite configurar a chave de acesso sem inseri-la diretamente no código-fonte.

### Inteligência artificial e integração

![Groq API](https://img.shields.io/badge/Groq-API-000000?style=flat-square)
![Whisper](https://img.shields.io/badge/OpenAI-Whisper-412991?style=flat-square)

- **Groq API:** serviço externo utilizado para processar os arquivos de áudio.
- **Whisper Large V3 Turbo:** modelo de reconhecimento e transcrição de fala.
- **Integração HTTP:** comunicação entre a aplicação Java e a API externa.
- **JSON:** formato utilizado para estruturar a resposta da transcrição.

### Conceitos de desenvolvimento

- **API REST:** exposição de funcionalidades por meio de endpoints HTTP.
- **Injeção de dependência:** utilização de construtores para fornecer dependências às classes.
- **Separação de responsabilidades:** divisão entre controller, service, model e exception.
- **Tratamento global de exceções:** utilização de `@RestControllerAdvice` para centralizar respostas de erro.
- **Configuração externa:** utilização de propriedades e variáveis de ambiente para parametrizar a aplicação.

## Arquitetura do projeto

A aplicação está organizada em pacotes que separam a exposição dos endpoints, o processamento das transcrições, a representação das respostas e o tratamento de exceções.

```text
src/
└── main/
    ├── java/
    │   └── com/
    │       └── example/
    │           └── falaapi/
    │               ├── FalaapiApplication.java
    │               │
    │               ├── controller/
    │               │   └── FalaController.java
    │               │
    │               ├── exception/
    │               │   └── GlobalExceptionHandler.java
    │               │
    │               ├── model/
    │               │   └── TranscriptionResponse.java
    │               │
    │               └── service/
    │                   └── TranscriptionService.java
    │
    └── resources/
        └── application.yml
```

### `FalaapiApplication.java`

Responsável por inicializar a aplicação Spring Boot e disponibilizar o contexto necessário para execução dos componentes.

### `FalaController.java`

Responsável por expor o endpoint de transcrição, receber os arquivos enviados pelo usuário e encaminhar as informações para a camada de serviço.

### `TranscriptionService.java`

Concentra a lógica de processamento da transcrição. Realiza a validação inicial do arquivo, prepara a requisição multipart e estabelece a comunicação com a API da Groq.

### `TranscriptionResponse.java`

Representa a estrutura de resposta da aplicação, contendo:

- `fileName`: nome do arquivo processado.
- `model`: modelo de inteligência artificial utilizado.
- `text`: conteúdo transcrito.

### `GlobalExceptionHandler.java`

Centraliza o tratamento de exceções e retorna respostas HTTP estruturadas para situações como arquivos inválidos, arquivos acima do limite permitido e problemas de configuração.

### `application.yml`

Armazena as configurações da aplicação, incluindo a porta do servidor, os limites de upload e os parâmetros de integração com a Groq.

## Endpoint

A aplicação disponibiliza o seguinte endpoint:

| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/api/fala/transcribe` | Recebe um arquivo de áudio e retorna sua transcrição. |

### Parâmetros da requisição

A requisição deve utilizar o formato `multipart/form-data`.

| Parâmetro | Tipo | Obrigatório | Descrição |
|---|---|---|---|
| `file` | MultipartFile | Sim | Arquivo de áudio a ser transcrito. |
| `language` | String | Não | Idioma do áudio, quando informado. |

### Exemplo de resposta

```json
{
  "fileName": "audio.mp3",
  "model": "whisper-large-v3-turbo",
  "text": "Olá, esta é uma demonstração de transcrição de áudio."
}
```

### Respostas de erro

A aplicação possui tratamento para diferentes situações:

| Status HTTP | Situação |
|---|---|
| `400 Bad Request` | Arquivo inválido ou formato não suportado. |
| `413 Payload Too Large` | Arquivo acima do limite permitido. |
| `500 Internal Server Error` | Problema de configuração, como ausência da chave da API. |

## Pré-requisitos

![Java](https://img.shields.io/badge/JDK-17%2B-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2%2B-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Groq](https://img.shields.io/badge/Groq-API%20Key-000000?style=for-the-badge)

Para executar o projeto, você precisará de:

- **JDK 17 ou superior:** necessário para executar a aplicação e compatível com o uso do `RestClient` nas versões correspondentes do Spring Framework.
- **Spring Boot:** versão compatível com o Spring Framework 6.1 ou superior.
- **Chave de API da Groq:** necessária para realizar as transcrições.
- **IDE ou terminal:** ambiente para executar a aplicação.
- **Git:** necessário para clonar o repositório.

## Configuração e execução

### 1. Clone o repositório

```bash
git clone https://github.com/SEU_USUARIO/NOME_DO_REPOSITORIO.git
```

### 2. Acesse a pasta do projeto

```bash
cd NOME_DO_REPOSITORIO
```

### 3. Configure a variável de ambiente

A aplicação utiliza a variável `GROQ_API_KEY` para acessar a API da Groq.

Obtenha sua chave de API na plataforma da Groq e configure a variável de ambiente antes de iniciar a aplicação.

**Windows PowerShell:**

```powershell
$env:GROQ_API_KEY="SUA_CHAVE_API"
```

**Linux ou macOS:**

```bash
export GROQ_API_KEY="SUA_CHAVE_API"
```

Não compartilhe sua chave de API nem a envie para o repositório.

### 4. Execute a aplicação

O comando depende do sistema de build utilizado no projeto.

Caso utilize Maven e possua o Maven Wrapper:

```bash
./mvnw spring-boot:run
```

No Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Caso utilize Gradle e possua o Gradle Wrapper:

```bash
./gradlew bootRun
```

A aplicação estará disponível na porta `8080`, conforme configurado no `application.yml`.

## Exemplo de utilização

A transcrição pode ser solicitada por meio de ferramentas como Postman, Insomnia ou cURL.

### Utilizando cURL

```bash
curl -X POST http://localhost:8080/api/fala/transcribe \
  -F "file=@audio.mp3" \
  -F "language=pt"
```

A aplicação encaminhará o arquivo para o serviço de transcrição e retornará o resultado em JSON.

### Exemplo de fluxo

```text
Cliente
   |
   | POST /api/fala/transcribe
   | multipart/form-data
   v
FalaController
   |
   v
TranscriptionService
   |
   | Validação do arquivo
   | Preparação da requisição
   v
Groq API
   |
   | Whisper Large V3 Turbo
   v
Texto transcrito
   |
   v
TranscriptionResponse
   |
   v
Resposta JSON
```

## Processo de desenvolvimento e aprendizado

Este projeto foi desenvolvido durante meu processo de exploração de inteligência artificial e integração de serviços externos.

Como não consegui dedicar tanto tempo aos estudos de Spring Boot neste período, utilizei o **Google Antigravity como ferramenta de apoio à implementação**, auxiliando na estruturação e construção do código.

O objetivo não foi apresentar o projeto como resultado de um domínio completo do framework, mas explorar uma aplicação prática envolvendo Java, API REST e inteligência artificial.

A implementação representa um ponto de partida para aprofundar meus conhecimentos em Spring Boot, especialmente na criação de endpoints, injeção de dependência, comunicação HTTP, tratamento de exceções e integração com serviços externos.

## Licença

Este projeto está previsto para ser distribuído sob a licença MIT.

A licença deverá ser formalizada por meio de um arquivo `LICENSE` na raiz do repositório.

## Autor

**Cauê Vieira Lopes**

[![GitHub](https://img.shields.io/badge/GitHub-Perfil-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/cauevieiraLopes)

---

![Java](https://img.shields.io/badge/Developed%20with-Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![AI](https://img.shields.io/badge/Exploring-Artificial%20Intelligence-412991?style=flat-square)
