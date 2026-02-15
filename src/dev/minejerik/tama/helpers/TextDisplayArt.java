package dev.minejerik.tama.helpers;

import dev.minejerik.tama.enums.MenuStateEnum;
import dev.minejerik.tama.records.GameState;

public class TextDisplayArt {

    public static String getArt(GameState gameState) {
        MenuStateEnum menuStateEnum = gameState.menuState().menuStateEnum();
        switch (gameState.currentMenu()) {
            case MAIN:
                if (gameState.menuState().lightOn()) {

                    if (gameState.menuState().Eating()) {
                        return """
                                =                   =
                                =   mmm yummyy      =
                                =                   =
                                =         \\ /       =
                                =         ₍^. .^₎⟆  =
                                """;
                    } else if (gameState.menuState().decliningToEat()) {
                        return """
                                =                   =
                                =  im not hungry    =
                                =                   =
                                =         \\ /       =
                                =         ₍^. .^₎⟆  =
                                """;
                    } else if (gameState.menuState().sleeping()) {
                        return """
                                =                   =
                                =   honk mimimi     =
                                =                   =
                                =         \\ /       =
                                =         ₍^. .^₎⟆  =
                                """;
                    }
                    return """
                            =                   =
                            =                   =
                            =                   =
                            =                   =
                            =         ₍^. .^₎⟆  =
                            """;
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

            case null, default:
                return String.format("smth fucked up </3%n%s doesn't exist yet%nkill minejerik for this%npress c to get back%n", gameState.currentMenu());
        }
    }
}
