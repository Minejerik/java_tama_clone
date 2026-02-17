package dev.minejerik.tama.displays;

import dev.minejerik.tama.Game;
import dev.minejerik.tama.enums.ActionPressed;
import dev.minejerik.tama.helpers.TextDisplayArt;
import dev.minejerik.tama.records.GameState;
import dev.minejerik.tama.records.PeriodicUpdate;

import java.util.Scanner;

public class TextDisplay extends Display {

    Scanner input = new Scanner(System.in);

    public TextDisplay(Game gameGiven) {
        super(gameGiven);
    }

    private void printGame(GameState gameState) {
        String[] options = {"f", "l", "p", "m", "c", "s", "d", "a"};

        if (gameState.currentSelected() != -1) {
            String optionSelected = options[gameState.currentSelected()];
//            options[gameState.currentSelected()] = String.format("\033[47m%s\033[0m", optionSelected.toUpperCase());
            options[gameState.currentSelected()] = optionSelected.toUpperCase();
        }
        if (gameState.menuState().alert()) {
            options[7] = String.format("\033[47m\033[30m%s\033[0m", options[7]);
        }

        System.out.println("=====================");
        System.out.printf("=   %s   %s   %s   %s   =%n", options[0], options[1], options[2], options[3]);
        System.out.print(TextDisplayArt.getArt(gameState));
        System.out.printf("=   %s   %s   %s   %s   =%n", options[4], options[5], options[6], options[7]);
        System.out.println("=====================");
//        System.out.println(gameState);
    }

    public ActionPressed getInput() {
        String inputGiven = "";
        do {
            System.out.print("What button? (A/B/C): ");
            inputGiven = input.nextLine();
        } while (!(inputGiven.equalsIgnoreCase("A") || inputGiven.equalsIgnoreCase("B") || inputGiven.equalsIgnoreCase("C")));

        if (inputGiven.equalsIgnoreCase("a")) {
            return ActionPressed.A;
        } else if (inputGiven.equalsIgnoreCase("b")) {
            return ActionPressed.B;
        } else {
            return ActionPressed.C;
        }
    }

    @Override
    public void startGame() {
        GameState gameState = this.game.getGameState();
        printGame(gameState);
        ActionPressed action = getInput();
        game.updateGameState(action);
        runGame();
    }

    @Override
    public void periodicResult(PeriodicUpdate periodicUpdate) {
//        System.out.println("input anything something changed");
    }

    public void runGame() {
        while (true) {
            GameState gameState = this.game.getGameState();
            printGame(gameState);
            ActionPressed action = getInput();
            game.updateGameState(action);
        }
    }
}
