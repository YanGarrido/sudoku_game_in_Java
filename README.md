# Sudoku (console)

Projeto Java simples para jogar Sudoku via linha de comando.

Resumo
- Aplicação console que carrega um template/board inicial (passado por argumentos) e permite ao usuário interagir via menu: iniciar jogo, inserir/remover números, visualizar board, verificar status, limpar e finalizar.

Pré-requisitos
- JDK (15+) instalado e configurado no PATH. (O projeto usa text blocks (`"""`) no `BoardTemplate`, recurso totalmente disponível a partir do Java 15.)
- Windows PowerShell (os exemplos abaixo usam PowerShell).

Estrutura do projeto (resumida)
- `src/Main.java` — launcher mínimo: analisa os argumentos e delega para a UI.
- `src/ConsoleUI.java` — interface de console com o menu e lógica de interação.
- `src/model/Board.java` — modelo do tabuleiro e lógica de validação/estado.
- `src/model/Space.java` — representa uma célula do tabuleiro.
- `src/model/GameStatusEnum.java` — enumera os status do jogo (NON_STARTED, INCOMPLETE, COMPLETE).
- `src/util/BoardTemplate.java` — template ASCII usado para imprimir o tabuleiro no console (usa text block Java).

Conceitos e funcionalidades Java usados
- Pacotes e classes: organização por pacote (`model`, `util`) e classes com responsabilidade clara (SRP - Single Responsibility Principle).
- Enum: `GameStatusEnum` para os estados do jogo (NON_STARTED, INCOMPLETE, COMPLETE).
- Coleções: `List<List<Space>>` como representação do tabuleiro (matriz de células, organizado por colunas e linhas).
- Generics: `List<T>` para tipagem segura em coleções.
- Streams e lambdas: uso da Stream API para processar o tabuleiro (flatMap, anyMatch, noneMatch) e para transformar `args` em `Map`.
- Collectors: `Collectors.toMap(...)` para transformar argumentos em um `Map<String,String>` de posições.
- `var`: inferência local de tipos (Java 10+) para tornar o código mais conciso em variáveis locais.
- `Scanner`: leitura de entrada do usuário no console (System.in).
- Wrappers e nullability: uso de `Integer` em vez de `int` para permitir valores nulos nas células não preenchidas.
- Formatação de strings: `String.formatted(...)` e `System.out.printf(...)` para interpolação e formatação de saída.
- Text blocks: blocos de texto multilinha (`"""`) em `BoardTemplate` para o template ASCII legível (Java 15+).
- Static imports: por exemplo `import static java.util.stream.Collectors.toMap;` para clareza.

Observação sobre compatibilidade Java
- Embora muitas APIs (Streams, Scanner) funcionem em Java 8+, este projeto usa text blocks (triple-quoted strings) que exigem Java 15+ para compilar sem flags adicionais. Também usa `var` (Java 10+). Recomenda-se JDK 15+.

Formato dos argumentos
A aplicação aceita argumentos no formato chave;valor, onde:
- chave é a posição no formato `col,linha` (ex.: `0,0`).
- valor é `expected,fixed` onde `expected` é o número esperado nessa posição e `fixed` é `true` ou `false` indicando se a célula é fixa.

Exemplo de argumentos curtos
- `"0,0;5,true"`  -> posição (0,0) tem o valor 5 e é fixa
- `"1,2;0,false"` -> posição (1,2) começa vazia (0) e não é fixa

Exemplo de jogo (argumentos completos)
Abaixo está um conjunto de argumentos que representa um tabuleiro inicial jogável. Você pode copiar e colar a linha inteira no PowerShell para iniciar o jogo com esse board (a primeira forma mostra os pares separados por espaço; logo abaixo há um comando `java` que passa cada par como argumento entre aspas):

Pares separados por espaço:

```
0,0;4,false 1,0;7,false 2,0;9,true 3,0;5,false 4,0;8,true 5,0;6,true 6,0;2,true 7,0;3,false 8,0;1,false 0,1;1,false 1,1;3,true 2,1;5,false 3,1;4,false 4,1;7,true 5,1;2,false 6,1;8,false 7,1;9,true 8,1;6,true 0,2;2,false 1,2;6,true 2,2;8,false 3,2;9,false 4,2;1,true 5,2;3,false 6,2;7,false 7,2;4,false 8,2;5,true 0,3;5,true 1,3;1,false 2,3;3,true 3,3;7,false 4,3;6,false 5,3;4,false 6,3;9,false 7,3;8,true 8,3;2,false 0,4;8,false 1,4;9,true 2,4;7,false 3,4;1,true 4,4;2,true 5,4;5,true 6,4;3,false 7,4;6,true 8,4;4,false 0,5;6,false 1,5;4,true 2,5;2,false 3,5;3,false 4,5;9,false 5,5;8,false 6,5;1,true 7,5;5,false 8,5;7,true 0,6;7,true 1,6;5,false 2,6;4,false 3,6;2,false 4,6;3,true 5,6;9,false 6,6;6,false 7,6;1,true 8,6;8,false 0,7;9,true 1,7;8,true 2,7;1,false 3,7;6,false 4,7;4,true 5,7;7,false 6,7;5,false 7,7;2,true 8,7;3,false 0,8;3,false 1,8;2,false 2,8;6,true 3,8;8,true 4,8;5,true 5,8;1,false 6,8;4,true 7,8;7,false 8,8;9,false
```

Comando `java` (cada par entre aspas) — PowerShell:

```
javac -d out src\**\*.java
java -cp out Main "0,0;4,false" "1,0;7,false" "2,0;9,true" "3,0;5,false" "4,0;8,true" "5,0;6,true" "6,0;2,true" "7,0;3,false" "8,0;1,false" "0,1;1,false" "1,1;3,true" "2,1;5,false" "3,1;4,false" "4,1;7,true" "5,1;2,false" "6,1;8,false" "7,1;9,true" "8,1;6,true" "0,2;2,false" "1,2;6,true" "2,2;8,false" "3,2;9,false" "4,2;1,true" "5,2;3,false" "6,2;7,false" "7,2;4,false" "8,2;5,true" "0,3;5,true" "1,3;1,false" "2,3;3,true" "3,3;7,false" "4,3;6,false" "5,3;4,false" "6,3;9,false" "7,3;8,true" "8,3;2,false" "0,4;8,false" "1,4;9,true" "2,4;7,false" "3,4;1,true" "4,4;2,true" "5,4;5,true" "6,4;3,false" "7,4;6,true" "8,4;4,false" "0,5;6,false" "1,5;4,true" "2,5;2,false" "3,5;3,false" "4,5;9,false" "5,5;8,false" "6,5;1,true" "7,5;5,false" "8,5;7,true" "0,6;7,true" "1,6;5,false" "2,6;4,false" "3,6;2,false" "4,6;3,true" "5,6;9,false" "6,6;6,false" "7,6;1,true" "8,6;8,false" "0,7;9,true" "1,7;8,true" "2,7;1,false" "3,7;6,false" "4,7;4,true" "5,7;7,false" "6,7;5,false" "7,7;2,true" "8,7;3,false" "0,8;3,false" "1,8;2,false" "2,8;6,true" "3,8;8,true" "4,8;5,true" "5,8;1,false" "6,8;4,true" "7,8;7,false" "8,8;9,false"
```

Exemplo de execução alternativo: colar todos os argumentos em uma única string (PowerShell aceita múltiplos argumentos; preferível usar cada argumento entre aspas como acima).

Observações e suposições
- Se nenhuma posição for passada para uma célula no `startGame`, a célula é inicializada como vazia e não fixa.
- A leitura de entrada assume entradas inteiras válidas; em casos de entradas inválidas (ex.: texto onde se espera número) a aplicação pode lançar InputMismatchException — um aprimoramento sugerido é capturar essa exceção e pedir nova entrada.

Melhorias sugeridas (próximos passos)
- Tornar a leitura mais robusta (tratar InputMismatchException e tokens inválidos).
- Permitir carregar templates de board a partir de arquivo (JSON/CSV) em vez de argumentos de linha de comando.
- Escrever testes unitários para `Board` e `Space`.
- Separar as mensagens de UI para facilitar tradução (i18n) ou testes.
