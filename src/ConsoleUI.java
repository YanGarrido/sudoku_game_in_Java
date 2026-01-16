import model.Board;
import model.Space;
import util.BoardTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;
import static util.BoardTemplate.BOARD_TEMPLATE;

public class ConsoleUI {

    private final Scanner scanner = new Scanner(System.in);
    private Board board;
    private final Map<String, String> positions;
    private final static int BOARD_LIMIT = 9;

    public ConsoleUI(Map<String, String> positions) {
        this.positions = positions;
    }

    public void run() {
        var option = -1;

        while (true) {
            System.out.println("Selecione uma das opções a seguir:");
            System.out.println("1 - Iniciar um novo jogo");
            System.out.println("2 - Colocar um novo número");
            System.out.println("3 - Remover um número");
            System.out.println("4 - Visualizarjogo atual");
            System.out.println("5 - Verificar status do jogo");
            System.out.println("6 - Limpar jogo");
            System.out.println("7 - Finalizar jogo");
            System.out.println("8 - Sair");

            option = scanner.nextInt();

            switch (option) {
                case 1 -> startGame();
                case 2 -> inputNumber();
                case 3 -> removeNumber();
                case 4 -> showCurrentGame();
                case 5 -> showGameStatus();
                case 6 -> clearGame();
                case 7 -> finishGame();
                case 8 -> System.exit(0);
                default -> System.out.println("Opção inválida, selecione uma das opções do menu");

            }

        }
    }

    private void startGame() {
        if (nonNull(board)) {
            System.out.println("O jogo já foi iniciado!");
            return;
        }

        List<List<Space>> spaces = new ArrayList<>();
        for (int i = 0; i < BOARD_LIMIT; i++) {
            spaces.add(new ArrayList<>());
            for (int j = 0; j < BOARD_LIMIT; j++) {
                var positionConfig = positions.get("%s,%s".formatted(i, j));
                if (positionConfig == null) {
                    // default to empty non-fixed space if no config provided
                    spaces.get(i).add(new Space(0, false));
                    continue;
                }
                var expected = Integer.parseInt(positionConfig.split(",")[0]);
                var fixed = Boolean.parseBoolean(positionConfig.split(",")[1]);
                var currentSpace = new Space(expected, fixed);
                spaces.get(i).add(currentSpace);

            }
        }
        board = new Board(spaces);
        System.out.println("Jogo iniciado com sucesso!");
    }

    private void inputNumber() {
        if (isNull(board)) {
            System.out.println("O jogo ainda  não foi iniciado!");
            return;
        }
        System.out.println("Informe a coluna em que o número será inserido");
        var col = runUntilGetValidNumber(0, 8);
        System.out.println("Informe a linha em que o número será inserido");
        var row = runUntilGetValidNumber(0, 8);

        System.out.printf("Informe o número que vai entrar na posição [%s,%s]\n", col, row);
        var value = runUntilGetValidNumber(1, 9);
        if (!board.changeValue(col, row, value)) {
            System.out.printf("A posição [%s,%s] tem um valor fixo\n", col, row);
        }
    }

    private void removeNumber() {
        if (isNull(board)) {
            System.out.println("O jogo ainda  não foi iniciado!");
            return;
        }
        System.out.println("Informe a coluna em que o número será inserido");
        var col = runUntilGetValidNumber(0, 8);
        System.out.println("Informe a linha em que o número será inserido");
        var row = runUntilGetValidNumber(0, 8);

        if (!board.clearValue(col, row)) {
            System.out.printf("A posição [%s,%s] tem um valor fixo\n", col, row);
        }
    }

    private void showCurrentGame() {
        if (isNull(board)) {
            System.out.println("O jogo ainda  não foi iniciado!");
            return;
        }

        var args = new Object[81];
        var argPos = 0;
        for (int i = 0; i < BOARD_LIMIT; i++) {
            for (var col : board.getSpaces()) {
                args[argPos++] = " " + ((isNull(col.get(i).getActual())) ? " " : col.get(i).getActual());
            }

        }
        System.out.println("Seu jogo se encontra da seguinte forma");
        System.out.printf(BOARD_TEMPLATE + "\n", args);
    }

    private void showGameStatus() {
        if (isNull(board)) {
            System.out.println("O jogo ainda  não foi iniciado!");
            return;
        }

        System.out.printf("O jogo atualmente se encontra no status: %s\n", board.getStatus().getLabel());
        if (board.hasErrors()) {
            System.out.println("O jogo contém erros!");
        } else {
            System.out.println("O jogo não contém erros!");
        }
    }

    private void clearGame() {
        if (isNull(board)) {
            System.out.println("O jogo ainda  não foi iniciado!");
            return;
        }

        System.out.println("Tem certeza que deseja limpar o seu jogo e perder todo o progresso? (sim/não)");
        var confirm = scanner.next();
        while (!confirm.equalsIgnoreCase("sim") && !confirm.equalsIgnoreCase("não")) {
            System.out.println("Informe sim ou não");
            confirm = scanner.next();
        }
        if (confirm.equalsIgnoreCase("sim")) {
            board.reset();
        }
    }

    private void finishGame() {
        if (isNull(board)) {
            System.out.println("O jogo ainda  não foi iniciado!");
            return;
        }
        if (board.gameIsFinished()) {
            System.out.println("Parabéns! Você finalizou o jogo com sucesso!");
            showCurrentGame();
            board = null;
        } else if (board.hasErrors()) {
            System.out.println("Seu jogo contém erros, verifique seu board e corrija-os antes de finalizar o jogo!");
        } else {
            System.out.println("Você ainda tem espaços em branco no seu board, finalize-o antes de finalizar o jogo!");
        }
    }

    private int runUntilGetValidNumber(final int min, final int max) {
        var current = scanner.nextInt();
        while (current < min || current > max) {
            System.out.printf("Informe um número entre %s e %s\n", min, max);
            current = scanner.nextInt();
        }
        return current;
    }

}
