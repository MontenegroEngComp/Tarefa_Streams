# Filtro de Mulheres com Streams

Atividade do curso Desenvolvedor Back-End Java (EBAC), Módulo 22: um programa de terminal que lê uma lista de pessoas, com nome e sexo, e imprime só as mulheres. O filtro usa a API de Streams e uma expressão lambda.

**Autora:** Clarisse Montenegro

## Objetivo

1. Ler do console uma lista de pessoas, separadas por vírgula.
2. Guardar todas as pessoas em memória, em uma `List<Pessoa>`.
3. A partir dela, criar outra lista só com as mulheres, usando lambda.
4. Imprimir essa nova lista no console.

```mermaid
flowchart LR
    A[Texto do console] -->|separar por vírgula| B[Itens]
    B -->|separar nome e sexo| C["List de Pessoa"]
    C -->|stream e filter| D["List só de mulheres"]
    D -->|forEach| E[Console]
```

## Formato da entrada

Todas as pessoas ficam na mesma linha, no formato `Nome - Sexo`, separadas por vírgula:

```text
Ana - Feminino, João - Masculino, Maria - Feminino
```

| Regra | Exemplo aceito |
|---|---|
| Os espaços em volta do traço e da vírgula são opcionais | `Ana-Feminino,João-Masculino` |
| O sexo pode ser a palavra ou a letra | `Feminino`, `Masculino`, `F` ou `M` |
| Maiúsculas e minúsculas são aceitas no sexo | `feminino`, `FEMININO`, `f` |
| O nome pode ter hífen | `Ana-Maria - Feminino` |

O nome com hífen funciona porque o programa procura o **último** traço do item, com `lastIndexOf`.

## Como o filtro funciona

A parte principal está no método `filtrarMulheres`, em [Main](src/streams/Main.java):

```java
return pessoas.stream()
        .filter(pessoa -> pessoa.getSexo().equalsIgnoreCase("Feminino"))
        .collect(Collectors.toList());
```

| Parte | Tipo de operação | O que faz |
|---|---|---|
| `stream()` | Criação | Começa o processamento dos elementos da lista |
| `filter(...)` | Intermediária | Recebe uma condição e mantém só os elementos em que ela é verdadeira |
| `collect(...)` | Terminal | Executa o processamento e guarda o resultado em uma nova lista |

- **`filter` sozinho não processa nada.** Operações intermediárias só descrevem o que deve ser feito. O trabalho acontece quando a operação terminal, `collect`, é chamada.
- **A lista original não muda.** `collect` cria outra lista, e `pessoas` continua com todos os cadastrados.
- **A lambda é a condição.** `filter` recebe um `Predicate<Pessoa>`, uma interface funcional cujo método abstrato, `test`, devolve `true` ou `false`. A lambda é a implementação desse método.

## Ambiente

| Item | Versão |
|---|---|
| Java (JDK) | 11 ou superior |
| JDK usado nos testes | 21.0.13, com o código compilado também em modo de compatibilidade com o Java 11 (`--release 11`) |

O projeto usa só a biblioteca padrão do Java. Não há dependências para instalar.

## Instalação

```powershell
git clone https://github.com/MontenegroEngComp/Tarefa_Streams.git
cd Tarefa_Streams
```

## Execução

Na raiz do projeto, compile e execute:

```powershell
javac -encoding UTF-8 -d out -sourcepath src src/streams/Main.java
java -cp out streams.Main
```

O primeiro comando gera os arquivos compilados na pasta `out/`, que fica fora do Git. O segundo inicia o programa.

Se os acentos aparecerem trocados no terminal do Windows, execute `chcp 65001` antes de iniciar o programa.

## Exemplos de entrada e saída

Lista completa:

```text
Digite as pessoas no formato Nome - Sexo, separadas por vírgula:
Exemplo: Ana - Feminino, João - Masculino
Ana - Feminino, João - Masculino, Maria - Feminino
Mulheres da lista:
Ana
Maria
```

Lista com itens inválidos:

```text
Digite as pessoas no formato Nome - Sexo, separadas por vírgula:
Exemplo: Ana - Feminino, João - Masculino
Ana Feminino, Bia - F, Clara - X
Ignorado, fora do formato: Ana Feminino
Ignorado, sexo não reconhecido: Clara - X
Mulheres da lista:
Bia
```

## Melhorias aplicadas

Além do que o enunciado pede, o projeto trata situações que a primeira versão não tratava:

| Melhoria | Antes | Agora |
|---|---|---|
| Sexo abreviado | `Ana - F` ficava fora da lista, sem aviso | `F` e `M` são aceitos |
| Sexo não reconhecido | `Bia - Feminina` ficava fora da lista, sem aviso | Mensagem que mostra o item ignorado |
| Pessoa sem nome | Em `Bia - Feminino, - Feminino`, a segunda pessoa entrava com o nome vazio | Mensagem que mostra o item ignorado |
| Vírgula sobrando | Gerava um aviso em branco | É desconsiderada |
| Entrada encerrada sem texto | O programa parava com `NoSuchElementException` | `Nenhuma pessoa foi digitada.` |
| Nomes com acento no console do Windows | A leitura usava a codificação padrão do Java, que pode ser diferente da do console | A leitura usa a codificação do próprio console |

## Cenários verificados

| Entrada | Resultado |
|---|---|
| `Ana - Feminino, João - Masculino, Maria - Feminino` | Ana e Maria |
| `Ana-Feminino,João-Masculino` | Ana |
| `Ana-Maria - feminino, Carlos - MASCULINO` | Ana-Maria |
| `João - Masculino` | `Nenhuma mulher foi encontrada na lista.` |
| `Ana Feminino, Bia - Feminino` | Aviso para `Ana Feminino`, depois Bia |
| `Ana - F, João - m, Bia - Feminina` | Aviso para `Bia - Feminina`, depois Ana |
| `Ana-Maria, Bia - Feminino` | Aviso para `Ana-Maria`, que está sem o sexo, depois Bia |
| `Bia - Feminino, - Feminino` | Aviso para o item sem nome, depois Bia |
| `Ana - Feminino,, Bia - Feminino,` | Ana e Bia, sem avisos |
| Linha em branco ou entrada encerrada | `Nenhuma pessoa foi digitada.` |

## Organização do código

| Onde | Responsabilidade |
|---|---|
| [Pessoa](src/streams/Pessoa.java) | Guarda o nome e o sexo |
| [Main](src/streams/Main.java), `main` | Lê a linha digitada e chama os outros métodos |
| `lerPessoas` | Transforma o texto em uma `List<Pessoa>` e avisa sobre os itens ignorados |
| `reconhecerSexo` | Aceita a palavra ou a letra |
| `filtrarMulheres` | Cria a nova lista com `stream`, `filter` e `collect` |
| `imprimirMulheres` | Imprime os nomes com `forEach`, ou avisa que não há mulheres |
| `codificacaoDaEntrada` | Define a codificação usada na leitura |

## Limites do projeto

- A lista é digitada de uma vez, em uma única linha. Um item ignorado não é perguntado de novo.
- A vírgula separa as pessoas, então um nome não pode conter vírgula.
- As mulheres são impressas na ordem em que foram digitadas, sem ordenação alfabética.
- Os dados ficam só na memória durante a execução. Não há gravação em arquivo.
