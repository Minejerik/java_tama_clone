package dev.minejerik.tama;

import dev.minejerik.tama.enums.ActionPressed;
import dev.minejerik.tama.enums.CurrentMenu;
import dev.minejerik.tama.enums.MenuState;

public class Game {
    int currentlySelected = -1;
    CurrentMenu currentMenu = CurrentMenu.MAIN;
    MenuState menuState = MenuState.NEUTRAL;


    private void changeMenu(CurrentMenu newMenu){
        switch (newMenu){
            case MAIN:
                menuState = MenuState.NEUTRAL;
                break;
            case FOOD:
                menuState = MenuState.FOOD_BURGER;
                break;
        }
        currentMenu = newMenu;
    }

    public void updateGameState(ActionPressed actionPressed){
        switch (currentMenu){
            case MAIN:
                switch (actionPressed){
                    case A:
                        currentlySelected ++;
                        if (currentlySelected > 7){
                            currentlySelected = 0;
                        }
                        break;
                    case B:
                        if (currentlySelected < 7) {
                            changeMenu(CurrentMenu.VALUES[currentlySelected+2]);
                        }
                    case C:
                        break;
                }
                break;
            case FOOD:
                switch (actionPressed){
                    case A:
                        if (menuState == MenuState.FOOD_BURGER){
                            menuState = MenuState.FOOD_SNACK;
                        }
                        break;
                    case B:
                        break;
                    case C:
                        changeMenu(CurrentMenu.MAIN);
                        break;
                }

        }
    }

    public GameState getGameState() {
        return new GameState(currentlySelected, currentMenu, menuState);
    }
}
