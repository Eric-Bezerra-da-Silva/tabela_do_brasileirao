# ⚽ Tabela do Brasileirão

Projeto em **Java** com **Spring Boot** que simula a classificação do Campeonato Brasileiro Série A: cadastra times, registra partidas e monta a tabela automaticamente.

Ele faz parte dos meus estudos em Ciência da Computação e está sendo construído **em etapas**. Cada etapa termina com algo que funciona e está testado, e só então eu avanço para a próxima.

**Status atual:** Etapa 1 concluída ✅ · Etapa 2 é a próxima 🔜

---

## 🧭 Plano de evolução

| Etapa | Foco | O que o projeto ganha | Status |
|-------|------|-----------------------|--------|
| **1** | Programação Orientada a Objetos | Regras do campeonato funcionando e testadas, rodando no console | ✅ Concluída |
| **2** | API REST (sem banco) | Endpoints HTTP, com os dados guardados em memória | 🔜 Próxima |
| **3** | Banco de dados | Dados salvos de verdade (H2 e depois PostgreSQL) | ⏳ Planejada |

**Regra do projeto:** só avanço de etapa quando a atual está com os testes passando.

---

## ✅ Etapa 1: POO (concluída)

O objetivo foi modelar o problema com classes bem feitas, sem se preocupar com banco, senha ou servidor.

### O que existe

| Classe | Responsabilidade |
|--------|------------------|
| `Time` | Guarda as estatísticas de um time (vitórias, empates, derrotas, gols). Pontos, jogos e saldo de gols são **calculados**, nunca guardados, para nunca ficarem contraditórios. |
| `Partida` | Representa uma partida já jogada: mandante, visitante e placar. Não muda depois de criada. |
| `Campeonato` | Junta tudo: cadastra times, registra partidas (atualizando os dois times de uma vez) e monta a classificação. |

### Regras implementadas

- Vitória vale 3 pontos, empate vale 1 e derrota vale 0.
- Gols negativos são rejeitados.
- Nome de time vazio é rejeitado.
- Um time não pode jogar contra ele mesmo.
- Não é possível cadastrar dois times com o mesmo id ou o mesmo nome.
- Uma partida inválida **não altera nada** (nem os times, nem a lista de partidas).

### Critérios de desempate da classificação

1. Pontos
2. Número de vitórias
3. Saldo de gols
4. Gols marcados
5. Ordem alfabética do nome

### Exemplo de resultado

```text
=== Classificação ===
#   Time           P   J   V   E   D  GP   SG
1   Fortaleza      6   2   2   0   0   5   +4
2   Flamengo       2   2   0   2   0   3   +0
3   Ceará          1   2   0   1   1   3   -1
4   Palmeiras      1   2   0   1   1   1   -3
```

*P = pontos, J = jogos, V = vitórias, E = empates, D = derrotas, GP = gols pró, SG = saldo de gols.*

### Conceitos praticados

- Classes, objetos, atributos e métodos
- Encapsulamento (atributos `private` e uma única forma de alterar os dados)
- Construtores com validação
- `Collections`, `ArrayList` e listas imutáveis (`Collections.unmodifiableList`)
- `Comparator` com vários critérios de ordenação
- `equals` e `hashCode`
- Tratamento de erros com `IllegalArgumentException`
- Testes automatizados com JUnit 5

---

## 🔜 Etapa 2: API REST (próxima)

Colocar uma camada web na frente das regras que já existem, **ainda sem banco de dados** (os dados ficam em memória e somem ao desligar).

### Plano

- [ ] Descomentar as dependências da Etapa 2 no `pom.xml`
- [ ] Criar o `Controller` com os endpoints abaixo
- [ ] Criar o `Service`, que usa o `Campeonato` por baixo
- [ ] Criar objetos próprios para entrada e saída da API (DTOs), em vez de expor as classes do domínio
- [ ] Devolver erros claros (por exemplo, `400` para gol negativo)
- [ ] Testar os endpoints

### Endpoints planejados

| Método | Caminho | O que faz |
|--------|---------|-----------|
| `GET` | `/times` | Lista os times |
| `POST` | `/times` | Cadastra um time |
| `POST` | `/partidas` | Registra uma partida |
| `GET` | `/classificacao` | Devolve a tabela ordenada |

### Estrutura prevista

```text
model/        → Time, Partida, Campeonato (já existem)
service/      → regras de uso (novo)
controller/   → endpoints (novo)
dto/          → objetos de entrada e saída (novo)
```

---

## ⏳ Etapa 3: Banco de dados (planejada)

Trocar a memória por um banco, para que os dados fiquem salvos.

- [ ] Começar com **H2** (banco em memória, sem instalar nada) para aprender JPA
- [ ] Transformar `Time` e `Partida` em entidades (`@Entity`, `@Id`)
- [ ] Criar os repositórios (`TimesRepository`, `PartidaRepository`)
- [ ] Trocar para **PostgreSQL**, configurando por `application.properties`
- [ ] Guardar a senha em variável de ambiente (`${DB_PASSWORD}`), **nunca** no GitHub

---

## 🛠️ Tecnologias

| Tecnologia | Uso | Etapa |
|------------|-----|-------|
| Java 21 | Linguagem principal | 1 |
| Maven | Dependências e build | 1 |
| JUnit 5 | Testes automatizados | 1 |
| Spring Boot | Base da aplicação | 1 (base) · 2 (web) |
| Spring Web | API REST | 2 |
| Spring Data JPA | Acesso ao banco | 3 |
| H2 e PostgreSQL | Banco de dados | 3 |
| Git e GitHub | Versionamento | todas |

---

## 🏗️ Estrutura atual do projeto

```text
tabela_brasileirao/
├── src/
│   ├── main/
│   │   ├── java/com/eric/tabela_brasileirao/
│   │   │   ├── model/
│   │   │   │   ├── Campeonato.java
│   │   │   │   ├── Partida.java
│   │   │   │   └── Time.java
│   │   │   ├── ExemploConsole.java
│   │   │   └── TabelaBrasileiraoApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/eric/tabela_brasileirao/
│           ├── model/
│           │   ├── CampeonatoTest.java
│           │   ├── PartidaTest.java
│           │   └── TimeTest.java
│           └── TabelaBrasileiraoApplicationTests.java
├── pom.xml
└── README.md
```

---

## 🚀 Como rodar

### Requisitos

- Java 21 ou superior
- Git

(O Maven já vem junto no projeto, pelo arquivo `mvnw`.)

### Baixar o projeto

```bash
git clone https://github.com/Eric-Bezerra-da-Silva/tabela_do_brasileirao.git
cd tabela_do_brasileirao
```

### Rodar os testes

```bash
./mvnw test
```

### Ver a classificação de exemplo no console

```bash
./mvnw compile
java -cp target/classes com.eric.tabela_brasileirao.ExemploConsole
```

Se os acentos aparecerem errados no Windows, use:

```bash
java -Dstdout.encoding=UTF-8 -cp target/classes com.eric.tabela_brasileirao.ExemploConsole
```

No Windows, troque `./mvnw` por `mvnw.cmd`.

> Na Etapa 1 **não é preciso banco de dados**. Ele só entra na Etapa 3.

---

## 🧪 Testes

Os testes cobrem as regras do domínio:

- `TimeTest`: pontuação, gols, saldo e validações
- `PartidaTest`: criação e validações da partida
- `CampeonatoTest`: registro de partidas, ordem da classificação, desempates e cadastro de times

---

## 📝 Boas práticas que estou seguindo

- Um commit por mudança, com mensagem clara (ex.: `feat: adiciona classe Partida`)
- Código testado antes de avançar de etapa
- Nenhuma senha ou dado sensível no repositório
- README sempre refletindo o que existe de verdade no código

---

## 👤 Autor

**Eric Bezerra**
