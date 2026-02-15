package dev.minejerik.tama;

import dev.minejerik.tama.enums.ActionPressed;
import dev.minejerik.tama.enums.CurrentMenu;
import dev.minejerik.tama.enums.MenuStateEnum;
import dev.minejerik.tama.records.GameState;
import dev.minejerik.tama.records.MenuState;

public class Game {
    int currentlySelected = -1;
    CurrentMenu currentMenu = CurrentMenu.MAIN;
    MenuStateEnum menuStateEnum = MenuStateEnum.NEUTRAL;

    boolean eating = false;
    boolean alert = false;
    boolean decliningToEat = false;

    boolean lightOn = true;
    boolean sleeping = false;

    int hunger = 0;
    int happy = 0;
    int discipline = 0;

    byte gameNum1 = 0;
    byte gameNum2 = 0;
    byte gameCount = 0;
    boolean gameShow = false;


    private void changeMenu(CurrentMenu newMenu) {
        switch (newMenu) {
            case MAIN:
                menuStateEnum = MenuStateEnum.NEUTRAL;
                break;
            case FOOD:
                menuStateEnum = MenuStateEnum.FOOD_BURGER;
                break;
            case LIGHT:
                if (lightOn) {
                    menuStateEnum = MenuStateEnum.LIGHT_ON;
                } else {
                    menuStateEnum = MenuStateEnum.LIGHT_OFF;
                }
                break;
            case GAME:
                menuStateEnum = MenuStateEnum.GAME_NEUTRAL;
                break;
        }
        currentMenu = newMenu;
    }

    public void updateGameState(ActionPressed actionPressed) {
        if (eating) {
            eating = false;
        }

        if (decliningToEat) {
            decliningToEat = false;
        }

        switch (currentMenu) {
            case MAIN:
                switch (actionPressed) {
                    case A:
                        currentlySelected++;
                        if (currentlySelected > 7) {
                            currentlySelected = 0;
                        }
                        break;
                    case B:
                        if (currentlySelected < 7) {
                            changeMenu(CurrentMenu.VALUES[currentlySelected + 2]);
                        }
                    case C:
                        break;
                }
                break;
            case FOOD:
                switch (actionPressed) {
                    case A:
                        if (menuStateEnum == MenuStateEnum.FOOD_BURGER) {
                            menuStateEnum = MenuStateEnum.FOOD_SNACK;
                        } else {
                            menuStateEnum = MenuStateEnum.FOOD_BURGER;
                        }
                        break;
                    case B:
                        if (hunger < 4) {
                            eating = true;
                            hunger++;
                        } else {
                            decliningToEat = true;
                        }
                        changeMenu(CurrentMenu.MAIN);
                        break;
                    case C:
                        changeMenu(CurrentMenu.MAIN);
                        break;
                }
                break;
            case LIGHT:
                switch (actionPressed) {
                    case A:
                        if (menuStateEnum == MenuStateEnum.LIGHT_ON) {
                            menuStateEnum = MenuStateEnum.LIGHT_OFF;
                        } else {
                            menuStateEnum = MenuStateEnum.LIGHT_ON;
                        }
                        break;
                    case B:
                        lightOn = menuStateEnum == MenuStateEnum.LIGHT_ON;
                        changeMenu(CurrentMenu.MAIN);
                        break;
                    case C:
                        changeMenu(CurrentMenu.MAIN);
                        break;
                }
                break;
            case GAME:
                switch (actionPressed) {
                    case A:
                        break;
                    case B:
                        break;
                    case C:
                        changeMenu(CurrentMenu.MAIN);
                        break;

                }

                break;
        }
    }

    public GameState getGameState() {
        return new GameState(currentlySelected, currentMenu, new MenuState(menuStateEnum, alert, eating, decliningToEat, lightOn, sleeping, gameNum1, gameNum2, gameCount, gameShow));
    }
}
