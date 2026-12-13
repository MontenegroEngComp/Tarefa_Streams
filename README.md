# Testes do Filtro de Mulheres com JUnit

Atividade do curso Desenvolvedor Back-End Java (EBAC), Módulo 23, testes parte 1: testes unitários, com JUnit 4, para o filtro de mulheres criado no Módulo 22. Eles verificam se a lista filtrada tem somente mulheres.

**Autora:** Clarisse Montenegro

Esta branch continua o projeto da branch [main](https://github.com/MontenegroEngComp/Tarefa_Streams/tree/main), que guarda a entrega do Módulo 22:

| Branch | Conteúdo |
|---|---|
| `main` | Módulo 22: o programa que filtra as mulheres com Streams |
| `Tarefa_Testes_Parte1` | Módulo 23: o mesmo programa, com o filtro em uma classe própria e os testes |

## Objetivo

1. Partir do projeto que separa as mulheres com Streams.
2. Criar um teste com JUnit para o filtro.
3. Verificar se a lista filtrada tem somente mulheres.

## O que mudou no código

No Módulo 22, `filtrarMulheres` era um método privado de `Main`, e um teste não consegue chamar um método privado. Agora ele é um método público de [FiltroPessoas](src/streams/FiltroPessoas.java):

```mermaid
flowchart LR
    Main -->|pessoas digitadas| FiltroPessoas
    FiltroPessoasTest -->|pessoas de exemplo| FiltroPessoas
```

Com isso, o teste verifica a regra do filtro sem digitar nada no console. Para quem usa o programa, o resultado é o mesmo de antes.

## Os testes

Todos estão em [FiltroPessoasTest](test/streams/FiltroPessoasTest.java):

| Teste | Entrada | O que verifica |
|---|---|---|
| `deveRetornarSomenteMulheres` | Ana, João e Maria | A lista tem 2 pessoas, e todas são mulheres |
| `deveRetornarListaVaziaQuandoNaoHaMulheres` | Só João | A lista fica vazia |
| `deveRetornarListaVaziaQuandoAEntradaEVazia` | Nenhuma pessoa | A lista fica vazia, sem erro |
| `deveIgnorarMaiusculasEMinusculas` | Ana com `FEMININO` | Ana entra na lista |
| `deveIgnorarPessoaSemSexoInformado` | Alex com sexo `null` e Ana | Só Ana entra na lista, sem erro |
| `naoDeveAlterarAListaOriginal` | Ana e João | A lista original continua com 2 pessoas |

O teste principal faz duas verificações, e as duas são necessárias:

| Verificação | O que garante |
|---|---|
| `assertEquals(2, mulheres.size())` | Nenhuma mulher se perdeu |
| `assertTrue(mulheres.stream().allMatch(...))` | Nenhum homem entrou |

Em uma lista vazia, `allMatch` devolve `true`. Sozinho, ele aprovaria um filtro que não devolve ninguém.

### Os testes encontram erros?

Para conferir, troquei `"Feminino"` por `"Masculino"` no filtro: 4 dos 6 testes falharam. Os dois que continuaram passando são os que não dependem do sexo filtrado, o da entrada vazia e o da lista original. Com a troca desfeita, os 6 passam.

A cobertura de `FiltroPessoas` é de 100%. `Main` aparece sem cobertura, porque estes testes verificam só o filtro.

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

O método `filtrarMulheres`, em [FiltroPessoas](src/streams/FiltroPessoas.java):

```java
return pessoas.stream()
        .filter(pessoa -> "Feminino".equalsIgnoreCase(pessoa.getSexo()))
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
| JUnit | 4.13.2 |
| Hamcrest Core | 1.3, exigido pelo JUnit 4 |

O programa usa só a biblioteca padrão do Java. As duas bibliotecas dos testes já estão na pasta `lib/`, então não é preciso baixar nada.

## Instalação

```powershell
git clone -b Tarefa_Testes_Parte1 https://github.com/MontenegroEngComp/Tarefa_Streams.git
cd Tarefa_Streams
```

## Como rodar os testes

**No VS Code**, com a extensão Extension Pack for Java: abra a pasta do projeto, clique na aba **Testing** (ícone de béquer) e execute `FiltroPessoasTest`. As pastas e as bibliotecas já estão configuradas em `.vscode/settings.json`.

**No terminal**, na raiz do projeto:

```powershell
javac -encoding UTF-8 -cp "lib/*" -d out -sourcepath "src;test" test/streams/FiltroPessoasTest.java
java -cp "out;lib/*" org.junit.runner.JUnitCore streams.FiltroPessoasTest
```

No Linux ou no macOS, troque `;` por `:` nos dois comandos. O resultado esperado termina com:

```text
OK (6 tests)
```

## Como executar o programa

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

O enunciado pede um teste que verifique se a lista tem somente mulheres. Além disso, esta etapa tem:

| Melhoria | Antes | Agora |
|---|---|---|
| Pessoa sem sexo informado (`null`) | O filtro parava com `NullPointerException` | A pessoa fica fora da lista, e um teste garante isso |
| Lista original | Nada garantia que ela não mudasse | Um teste verifica que ela continua igual |

O caso do `null` não acontece pelo console, porque `Main` já recusa o item sem sexo. Ele passou a importar quando o filtro virou um método público, que qualquer classe pode chamar. O teste foi escrito primeiro, falhou, e só depois o filtro foi corrigido.

As melhorias do Módulo 22 estão no [README da main](https://github.com/MontenegroEngComp/Tarefa_Streams/tree/main#melhorias-aplicadas).

## Cenários verificados no programa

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
| [FiltroPessoas](src/streams/FiltroPessoas.java) | Cria a nova lista com `stream`, `filter` e `collect` |
| [FiltroPessoasTest](test/streams/FiltroPessoasTest.java) | Testa o filtro |
| [Main](src/streams/Main.java), `main` | Lê a linha digitada e chama os outros métodos |
| `Main`, `lerPessoas` | Transforma o texto em uma `List<Pessoa>` e avisa sobre os itens ignorados |
| `Main`, `reconhecerSexo` | Aceita a palavra ou a letra |
| `Main`, `imprimirMulheres` | Imprime os nomes com `forEach`, ou avisa que não há mulheres |
| `Main`, `codificacaoDaEntrada` | Define a codificação usada na leitura |

## Limites do projeto

- Os testes cobrem só o filtro. A leitura do console foi verificada à mão, com os cenários acima.
- A lista é digitada de uma vez, em uma única linha. Um item ignorado não é perguntado de novo.
- A vírgula separa as pessoas, então um nome não pode conter vírgula.
- As mulheres são impressas na ordem em que foram digitadas, sem ordenação alfabética.
- Os dados ficam só na memória durante a execução. Não há gravação em arquivo.
