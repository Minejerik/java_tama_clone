package dev.minejerik.tama.helpers;

import dev.minejerik.tama.enums.MenuStateEnum;
import dev.minejerik.tama.records.GameState;
import dev.minejerik.tama.records.MenuState;

public class TextDisplayArt {
    public static String generateMainArt(GameState gameState) {
        boolean speaking = false;
        String speech = "smth broke";
        String output = String.format("=                   =%n");

        MenuState menuState = gameState.menuState();

        if (menuState.eating()) {
            speaking = true;
            speech = "mmm yummyy";
        } else if (menuState.decliningToEat()) {
            speaking = true;
            speech = "im not hungry";
        } else if (menuState.sleeping()) {
            speaking = true;
            speech = "honk mimimi";
        } else if (menuState.medicated()) {
            speaking = true;
            speech = "ty for meds";
        } else if (menuState.refusingMedication()) {
            speaking = true;
            speech = "im not sick";
        } else if (menuState.cleaned()) {
            speaking = true;
            speech = "ty for clean";
        } else if (menuState.scolded()) {
            speaking = true;
            speech = "no more troll";
        }

        if (speaking) {
            output += String.format("=   %-15s =%n", speech);
        } else {
            output += String.format("=                   =%n");
        }

        String ailments = gameState.menuState().poop() ? "<poop> " : "";
        ailments += gameState.menuState().sick() ? "<sick>" : "";

        output += String.format("= %-17s =%n", ailments);

        output += speaking ? String.format("=         \\ /       =%n") : String.format("=                   =%n");
        output += String.format("=         ₍^. .^₎⟆  =%n");

        return output;
    }

    public static String getArt(GameState gameState) {
        MenuStateEnum menuStateEnum = gameState.menuState().menuStateEnum();
        switch (gameState.currentMenu()) {
            case MAIN:
                if (gameState.menuState().lightOn()) {
                    return generateMainArt(gameState);
                } else {
                    return """
                            =                   =
                            =                   =
                            =                   =
                            =                   =
                            =                   =
                            """;
                }
            case FOOD:
                switch (menuStateEnum) {
                    case FOOD_BURGER:
                        return """
                                =                   =
                                =    -->    burger  =
                                =                   =
                                =           snack   =
                                =                   =
                                """;
                    case FOOD_SNACK:
                        return """
                                =                   =
                                =           burger  =
                                =                   =
                                =    -->    snack   =
                                =                   =
                                """;
                }
                break;
            case LIGHT:
                switch (menuStateEnum) {
                    case LIGHT_ON:
                        return """
                                =                   =
                                =    -->    on      =
                                =                   =
                                =           off     =
                                =                   =
                                """;
                    case LIGHT_OFF:
                        return """
                                =                   =
                                =           on      =
                                =                   =
                                =    -->    off     =
                                =                   =
                                """;
                }
                break;
            case GAME:
                switch (menuStateEnum) {
                    case GAME_NEUTRAL, GAME_CELEBRATE, GAME_SAD:
                        String output = String.format("=        %d/5        =%n", gameState.menuState().gameCount() + 1);
                        output += String.format("=   %d           %s   =%n", gameState.menuState().gameNum1(), gameState.menuState().gameShow() ? gameState.menuState().gameNum2() : "?");

                        switch (menuStateEnum) {
                            case GAME_NEUTRAL:
                                output += """
                                        =                   =
                                        =                   =
                                        =      ₍^. .^₎⟆     =
                                        """;
                                break;
                            case GAME_CELEBRATE:
                                output += """
                                        =        :))        =
                                        =      ₍^. .^₎⟆     =
                                        =                   =
                                        """;
                                break;
                            case GAME_SAD:
                                output += """
                                        =                   =
                                        =        :((        =
                                        =      ₍^. .^₎⟆     =
                                        """;
                                break;
                        }
                        return output;
                    case GAME_WIN:
                        return String.format("""
                                =                   =
                                =        %d/5        =
                                =      +1 happy     =
                                =                   =
                                =      ₍^. .^₎⟆     =
                                """, gameState.menuState().gameWinCount());
                    case GAME_LOSS:
                        return String.format("""
                                =                   =
                                =        %d/5        =
                                =                   =
                                =        :((        =
                                =      ₍^. .^₎⟆     =
                                """, gameState.menuState().gameWinCount());
                }
            case MEDICINE:
                switch (menuStateEnum) {
                    case MEDICINE_NEUTRAL:
                        return """
                                =                   =
                                =             _|_   =
                                =             | |   =
                                =             ‾|‾   =
                                =              ‾    =
                                """;
                    case MEDICINE_SHOT:
                        return """
                                =                   =
                                =             _|_   =
                                =       -->   | |   =
                                =             ‾|‾   =
                                =              ‾    =
                                """;
                }
                break;
            case CLEAN:
                switch (menuStateEnum) {
                    case CLEAN_NEUTRAL:
                        return """
                                =                   =
                                =          ----|    =
                                =          ‾‾| |    =
                                =           /   \\   =
                                =           \\___/   =
                                """;
                    case CLEAN_DUCK:
                        return """
                                =                   =
                                =          ----|    =
                                =          ‾‾| |    =
                                =    -->    /   \\   =
                                =           \\___/   =
                                """;
                }
                break;
            case SCALE:
                switch (menuStateEnum) {
                    case SCALE_NORMAL:
                        return String.format("""
                                =                   =
                                =                   =
                                =  AGE: %-4s Years  =
                                =                   =
                                =                   =
                                """, gameState.menuState().stats().age());
                    case SCALE_DISCIPLINE:
                        return String.format("""
                                =                   =
                                =   DISCIPLINE____  =
                                =   |%-12s|  =
                                =   ‾‾‾‾‾‾‾‾‾‾‾‾‾‾  =
                                =                   =
                                """, "===".repeat(gameState.menuState().stats().discipline()));
                    case SCALE_HUNGER:
                        return String.format("""
                                =                   =
                                =  HUNGER           =
                                =  %-16s =
                                =                   =
                                =                   =
                                """, "(*) ".repeat(gameState.menuState().stats().hunger()) + "( ) ".repeat(4 - gameState.menuState().stats().hunger()));
                    case SCALE_HAPPY:
                        return String.format("""
                                =                   =
                                =  HAPPY            =
                                =  %-16s =
                                =                   =
                                =                   =
                                """, "(*) ".repeat(gameState.menuState().stats().happiness()) + "( ) ".repeat(4 - gameState.menuState().stats().happiness()));

                }
                break;
            case SCOLD:
                switch (menuStateEnum) {
                    case SCOLD_NEUTRAL:
                        return """
                                =                   =
                                =            /‾‾\\   =
                                =            \\__/   =
                                =            /      =
                                =                   =
                                """;
                    case SCOLD_SCOLD:
                        return """
                                =                   =
                                =            /‾‾\\   =
                                =   -->      \\__/   =
                                =            /      =
                                =                   =
                                """;
                }
                break;
            case DEAD:
                return """
                        =        RIP        =
                        =   tama has died   =
                        =  restart =        =
                        =          new tama =
                        =  tyy for playing  =
                        """;
            case null, default:
                return String.format("smth fucked up </3%n%s doesn't exist yet%nkill minejerik for this%n%n", gameState.currentMenu() + String.valueOf(gameState.menuState().menuStateEnum()));
        }
        return "";
    }
}
