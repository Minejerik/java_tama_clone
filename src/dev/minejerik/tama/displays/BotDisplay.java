package dev.minejerik.tama.displays;

import dev.minejerik.tama.Game;
import dev.minejerik.tama.enums.ActionPressed;
import dev.minejerik.tama.helpers.TextDisplayArt;
import dev.minejerik.tama.records.GameState;
import dev.minejerik.tama.records.PeriodicUpdate;
import net.dv8tion.jda.api.EmbedBuilder;
import net.dv8tion.jda.api.entities.MessageEmbed;
import net.dv8tion.jda.api.entities.User;

import java.awt.*;
import java.util.Scanner;

public class BotDisplay extends Display {

    Scanner input = new Scanner(System.in);

    User user;

    public boolean muted = false;

    public BotDisplay(Game gameGiven, User userGiven) {
        super(gameGiven);
        user = userGiven;
    }

    public String printGame(GameState gameState) {
        String[] options = {"f", "l", "p", "m", "c", "s", "d", "a"};

        if (gameState.currentSelected() != -1) {
            String optionSelected = options[gameState.currentSelected()];
//            options[gameState.currentSelected()] = String.format("\033[47m%s\033[0m", optionSelected.toUpperCase());
            options[gameState.currentSelected()] = optionSelected.toUpperCase();
        }
        if (gameState.menuState().alert()) {
            options[7] = "A";
        }

        String output = "";

        output += String.format("=====================%n");
        output += String.format("=   %s   %s   %s   %s   =%n", options[0], options[1], options[2], options[3]);
        output += TextDisplayArt.getArt(gameState);
        output += String.format("=   %s   %s   %s   %s   =%n", options[4], options[5], options[6], options[7]);
        output += String.format("=====================%n");
//        output += String.valueOf(gameState);
        return output;
    }

    @Override
    public void startGame() {
//        GameState gameState = this.game.getGameState();
//        printGame(gameState);
//        ActionPressed action = getInput();
//        game.updateGameState(action);
//        runGame();
    }

    @Override
    public void periodicResult(PeriodicUpdate periodicUpdate) {
//        System.out.println("input anything something changed");
        if (periodicUpdate.alert() && !muted) {

            EmbedBuilder eb = new EmbedBuilder();
            eb.setColor(new Color(225, 183, 112));
            eb.setTitle("Tamabotchi Alert!");
            eb.setFooter("/mute to stop");

            MessageEmbed embed = eb.build();

            user.openPrivateChannel().
                    flatMap(
                            privateChannel -> privateChannel.sendMessageEmbeds(embed)
                    ).queue();
        }
    }

    public void runGame(ActionPressed actionPressed) {
        game.updateGameState(actionPressed);
//        while (true) {
//            GameState gameState = this.game.getGameState();
//            printGame(gameState);
//            ActionPressed action = getInput();
//            game.updateGameState(action);
//        }
    }
}
