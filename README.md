# Sorteio Justo

Aplicação web para montar times de pelada. Informe quantos times vão jogar, adicione os atletas e escolha entre distribuir os jogadores aleatoriamente ou equilibrar as equipes por nível de habilidade.

**Status** — Em desenvolvimento, com os dois modos de sorteio disponíveis para execução local.

## Índice

- [Sobre o projeto](#sobre-o-projeto)
- [Funcionalidades](#funcionalidades)
- [Tecnologias](#tecnologias)
- [Arquitetura](#arquitetura)
- [Instalação e execução](#instalação-e-execução)
- [Estrutura do código](#estrutura-do-código)
- [Demonstração da API](#demonstração-da-api)
- [Testes](#testes)
- [Autoria e referências](#autoria-e-referências)

## Sobre o projeto

Montar os times de uma pelada exige distribuir os participantes e, dependendo do grupo, considerar a diferença de habilidade entre eles. O Sorteio Justo resolve as duas situações em um formulário. A aplicação nasceu no terminal e ganhou uma interface web que reaproveita a modelagem e os algoritmos de sorteio em Java.

## Funcionalidades

| Recurso | Comportamento |
| --- | --- |
| Organização da pelada | Defina pelo menos dois times e adicione ou remova atletas antes de sortear. É preciso informar pelo menos um atleta por time. |
| Sorteio aleatório | Embaralha os atletas e os distribui em rodízio. |
| Sorteio por rank | Converte os ranks A, B, C e D em coeficientes de rendimento (CIR) de 1 a 4 e distribui os atletas em zigue-zague para aproximar os totais. |
| Resultado | Exibe os integrantes de cada time e, no modo por rank, o CIR total de cada equipe. Os dados do formulário ficam disponíveis para um novo sorteio. |

## Tecnologias

| Área | Ferramentas |
| --- | --- |
| Back-end | Java 25, Spring Boot 4.1.1, Spring MVC e Jakarta Bean Validation |
| Front-end | HTML, CSS e JavaScript com Fetch API |
| Build | Apache Maven 3.10.0, via Maven Wrapper |
| Testes | JUnit e Spring Boot Test |

## Arquitetura

O Spring Boot serve a interface e a API no mesmo processo. Isso permite executar o projeto com um único comando. O domínio fica em classes Java que o programa de terminal também pode usar.

```mermaid
flowchart LR
    A["Formulário web"] -->|"POST /api/sorteios"| B["SorteioController"]
    B -->|"SorteioRequest validado"| C["SorteioService"]
    C -->|"Cria a pelada e chama sortear()"| D["Modelos de domínio"]
    D -->|"Times e atletas"| C
    C -->|"SorteioResponse"| B
    B -->|"JSON do resultado ou erro"| A
```

- **Controller e DTOs.** O controller cuida do HTTP. Os DTOs descrevem os dados de entrada e saída e mantêm o contrato da API independente das classes usadas no sorteio.
- **Service e domínio.** O service verifica regras que dependem de vários campos, como a quantidade de atletas por time e a presença de rank no modo rankeado. Em seguida, prepara a pelada. A chamada a `sortear()` executa a estratégia da instância criada, `PeladaJusta` ou `PeladaRandom`.
- **Persistência.** Cada pedido envia a lista completa de atletas e gera um resultado em memória. O projeto dispensa um repository nesse fluxo. Para guardar o histórico de peladas ou reutilizar um cadastro, o service poderia chamar um repository para gravar e consultar esses dados.

## Instalação e execução

**Pré-requisitos.** JDK 25, Git, navegador e conexão para baixar as dependências na primeira execução. O Maven Wrapper usa a versão de Maven definida no projeto.

```bash
git clone https://github.com/devarthuraugusto/SorteioJusto.git
cd SorteioJusto/sorteio-times
./mvnw spring-boot:run
```

No Windows, execute `mvnw.cmd spring-boot:run`. Com o servidor em execução, abra [localhost:8080](http://localhost:8080/). Escolha um modo, preencha os atletas e clique em **Sortear times**.

### Empacotar e executar o JAR

No diretório `sorteio-times`, execute:

```bash
./mvnw clean package
java -jar target/sorteio-times-0.0.1-SNAPSHOT.jar
```

O JAR inclui o front-end. Para executar em outra porta, acrescente `--server.port=3000` ao comando `java -jar`.

## Estrutura do código

```text
SorteioJusto/
├── Projeto/src/                  # Programa de terminal e elenco de exemplo
└── sorteio-times/                # Módulo Maven da aplicação web
    └── src/
        ├── main/
        │   ├── java/com/devarthuraugusto/sorteiotimes/
        │   │   ├── controller/
        │   │   ├── dto/
        │   │   ├── model/
        │   │   └── service/
        │   └── resources/static/
        └── test/java/
```

### Aplicação e API

| Arquivo | Responsabilidade |
| --- | --- |
| `SorteioTimesApplication.java` | Inicializa o servidor. A anotação `@SpringBootApplication` habilita a configuração automática e a descoberta dos componentes do projeto. |
| `controller/SorteioController.java` | Atende `POST /api/sorteios`. Converte e valida o corpo com `@RequestBody` e `@Valid`, delega ao service e responde com HTTP 400 quando a entrada é inválida. |
| `dto/SorteioRequest.java` | Define o modo, a quantidade de times e a lista de atletas recebidos pela API. Aplica validação declarativa a campos obrigatórios, nomes e quantidade mínima de times. |
| `dto/SorteioResponse.java` | Define o JSON de saída com os times e seus integrantes. No modo aleatório, os campos de rank e CIR recebem `null`. |
| `service/SorteioService.java` | Valida a combinação dos dados, cria uma pelada por pedido, adiciona times e atletas, executa o sorteio e transforma o resultado em DTOs. |

### Domínio

| Arquivo em `model/` | Responsabilidade |
| --- | --- |
| `Atleta.java` | Representa um participante. O construtor exige um nome preenchido e remove espaços nas extremidades. |
| `AtletaRankeado.java` | Especializa o atleta com um rank e obtém o CIR dele a partir de `ERank`. |
| `ERank.java` | Centraliza os ranks aceitos e seus coeficientes (A = 1, B = 2, C = 3, D = 4). |
| `Pelada.java` | Guarda os times, os atletas e a data. Centraliza o cadastro e as validações básicas e define o contrato `sortear()`. |
| `PeladaJusta.java` | Limpa os times, embaralha os atletas para variar a ordem em caso de empate, ordena por CIR e distribui em zigue-zague. |
| `PeladaRandom.java` | Limpa os times, embaralha os atletas e usa o resto da divisão pelo número de times para distribuí-los em rodízio. Assim, um novo sorteio na mesma pelada começa com os times vazios. |
| `Time.java` | Guarda o nome e os integrantes de uma equipe e calcula a soma dos coeficientes dos atletas rankeados. |

### Recursos e teste de contexto

| Arquivo | Responsabilidade |
| --- | --- |
| `resources/application.properties` | Define o nome da aplicação e impede que valores decimais no JSON sejam convertidos silenciosamente para inteiros. |
| `resources/static/index.html` | Estrutura o formulário e a área de resultado. O Spring Boot entrega esse arquivo na rota `/`. |
| `resources/static/styles.css` | Organiza o formulário e o resultado em duas colunas em telas largas e em uma coluna em telas menores. Define também os estados visuais dos controles. |
| `resources/static/app.js` | Gerencia as linhas de atletas, exibe ranks conforme o modo, envia o JSON e renderiza os resultados ou erros. Insere os nomes como texto na página. |
| `SorteioTimesApplicationTests.java` | Usa `@SpringBootTest` para verificar se o Spring consegue inicializar a aplicação e carregar seus componentes. |

## Demonstração da API

Com a aplicação rodando na porta padrão, envie quatro atletas, um de cada rank, para formar dois times:

```bash
curl -i http://localhost:8080/api/sorteios \
  -H 'Content-Type: application/json' \
  -d '{
    "modo": "RANKEADO",
    "quantidadeTimes": 2,
    "atletas": [
      {"nome": "Ana", "rank": "A"},
      {"nome": "Bruno", "rank": "B"},
      {"nome": "Caio", "rank": "C"},
      {"nome": "Duda", "rank": "D"}
    ]
  }'
```

A API retorna HTTP 200 com dois times. Neste exemplo, cada um recebe dois atletas e soma **5 pontos de CIR**. Para usar o modo aleatório, envie `"modo": "ALEATORIO"` e informe apenas o nome de cada atleta.

Se o pedido omitir o rank de algum atleta no modo rankeado, a API retorna HTTP 400:

```json
{"mensagem": "Informe o rank de cada atleta."}
```

## Testes

Em `sorteio-times`, rode `./mvnw test` para executar o teste de contexto incluído no repositório. Para verificar o sorteio pelo navegador, use quatro atletas e dois times nos dois modos e confira se cada atleta aparece uma única vez. No modo por rank, atribua A, B, C e D para reproduzir o resultado da demonstração.

## Autoria e referências

- **Autoria do projeto** — [Arthur (@devarthuraugusto)](https://github.com/devarthuraugusto)
- **Referência para a estrutura do README** — [Template do Prof. Dr. João Paulo Aramuni](https://github.com/joaopauloaramuni/desenvolvimento-e-integracao-de-aplicacoes-web/blob/main/TEMPLATES/template_README.md)
- **Documentação técnica** — [Spring Boot](https://docs.spring.io/spring-boot/reference/) · [Maven Wrapper](https://maven.apache.org/wrapper/) · [Fetch API](https://developer.mozilla.org/pt-BR/docs/Web/API/Fetch_API)
