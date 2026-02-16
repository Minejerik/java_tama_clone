package dev.minejerik.tama;

import dev.minejerik.tama.enums.ActionPressed;
import dev.minejerik.tama.enums.AlertReason;
import dev.minejerik.tama.enums.CurrentMenu;
import dev.minejerik.tama.enums.MenuStateEnum;
import dev.minejerik.tama.records.GameState;
import dev.minejerik.tama.records.MenuState;
import dev.minejerik.tama.records.PeriodicUpdate;
import dev.minejerik.tama.records.Stats;

import java.util.Random;

public class Game {
    int currentlySelected = -1;
    CurrentMenu currentMenu = CurrentMenu.MAIN;
    MenuStateEnum menuStateEnum = MenuStateEnum.NEUTRAL;

    Random randomNumber = new Random();


    boolean eating = false;
    boolean medicated = false;
    boolean cleaned = false;
    boolean refusingMedication = false;
    boolean alert = false;
    boolean decliningToEat = false;
    boolean dead = false;

    AlertReason alertReason = AlertReason.NOTHING;

    boolean lightOn = true;
    boolean sleeping = false;

    int sickCount = 0;
    boolean sick = false;
    boolean poop = false;
    boolean scolded = false;

    int ailmentTimer = 0; // when at 3, dead :broken_heart:

    int hunger = 0;
    int happy = 0;
    int discipline = 0;

    int sleepCounter = 5; // time until sleeping, or until wake if sleeping is true
    int age = 0;

    int gameNum1 = 0;
    int gameNum2 = 0;
    int gameWinCount = 0;
    byte gameCount = 0;
    boolean gameShow = false;
    boolean playingGame = true;
    boolean gameWin = false;
    boolean gameOver = false;

    public PeriodicUpdate updatePeriodic() {
        int random = randomNumber.nextInt(10);

        sleepCounter--;
        if (sleepCounter == 0) {
            if (sleeping) {
                age++;
                sleeping = false;
                sleepCounter = 16;
            } else {
                sleeping = true;
                sleepCounter = 8;
            }
        }

        if (!sleeping) {
            if (poop || sick || hunger == 0 || happy == 0) {
                ailmentTimer++;
            }

            if (ailmentTimer > 3) {
                dead = true;
                alert = true;
                alertReason = AlertReason.DEAD;
            }

            if (random > 5 && random != 9) {
                if (hunger > 1) {
                    hunger--;
                    poop = true;
                    alert = true;
                    alertReason = AlertReason.POOP;
                }
                if (hunger == 0) {
                    alert = true;
                    alertReason = AlertReason.NO_HUNGER;
                }
            } else if (random < 5) {
                if (happy > 1) {
                    happy--;
                }
                if (happy == 0) {
                    alert = true;
                    alertReason = AlertReason.NO_HAPPY;
                }
            } else {
                if (discipline != 4) {
                    alert = true;
                    alertReason = AlertReason.TROLL;
                }
            }

            if (random == 9) {
                sick = true;
                sickCount = randomNumber.nextInt(1, 4);
                alert = true;
                alertReason = AlertReason.SICK;
            }

        }
        return new PeriodicUpdate(alert);
    }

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
                gameWinCount = 0;
                gameCount = 0;
                gameShow = false;
                playingGame = true;
                gameWin = false;
                gameOver = false;
                gameNum1 = randomNumber.nextInt(1, 10);
                gameNum2 = randomNumber.nextInt(1, 10);
                if (gameNum1 == gameNum2) {
                    gameNum2 = 3;
                }
                break;
            case MEDICINE:
                menuStateEnum = MenuStateEnum.MEDICINE_NEUTRAL;
                break;
            case CLEAN:
                menuStateEnum = MenuStateEnum.CLEAN_NEUTRAL;
                break;
            case SCALE:
                menuStateEnum = MenuStateEnum.SCALE_NORMAL;
                break;
            case SCOLD:
                menuStateEnum = MenuStateEnum.SCOLD_NEUTRAL;
                break;
        }
        currentMenu = newMenu;
    }

    public void updateGameState(ActionPressed actionPressed) {

        if (sleeping) {
            changeMenu(CurrentMenu.MAIN);
        }

        if (dead) {
            changeMenu(CurrentMenu.DEAD);
            return;
        }

        if (eating) {
            eating = false;
        }

        if (scolded) {
            scolded = false;
        }

        if (decliningToEat) {
            decliningToEat = false;
        }

        if (medicated) {
            medicated = false;
        }

        if (refusingMedication) {
            refusingMedication = false;
        }

        if (cleaned) {
            cleaned = false;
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
                        if (currentlySelected < 7 && !sleeping) {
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
                        if (menuStateEnum == MenuStateEnum.FOOD_BURGER) {
                            if (hunger < 4) {
                                eating = true;
                                hunger++;
                                if (alertReason == AlertReason.NO_HUNGER) {
                                    alert = false;
                                    alertReason = AlertReason.NOTHING;
                                }
                            } else {
                                decliningToEat = true;
                            }
                        } else if (menuStateEnum == MenuStateEnum.FOOD_SNACK) {
                            if (happy < 4) {
                                eating = true;
                                happy++;
                                if (alertReason == AlertReason.NO_HAPPY) {
                                    alert = false;
                                    alertReason = AlertReason.NOTHING;
                                }
                            } else {
                                decliningToEat = true;
                            }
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
                        if (gameOver) {
                            changeMenu(CurrentMenu.MAIN);
                        }
                        if (playingGame) {
                            gameWin = gameNum1 > gameNum2;
                            playingGame = false;
                            gameShow = true;
                        } else {
                            gameShow = false;
                            playingGame = true;
                            menuStateEnum = MenuStateEnum.GAME_NEUTRAL;
                        }
                        break;
                    case B:
                        if (gameOver) {
                            changeMenu(CurrentMenu.MAIN);
                        }
                        if (playingGame) {
                            gameWin = gameNum1 < gameNum2;
                            playingGame = false;
                            gameShow = true;
                        } else {
                            gameShow = false;
                            playingGame = true;
                            menuStateEnum = MenuStateEnum.GAME_NEUTRAL;
                        }
                        break;
                    case C:
                        changeMenu(CurrentMenu.MAIN);
                        break;
                }

                if (playingGame) {
                    gameNum1 = randomNumber.nextInt(1, 9);
                    gameNum2 = randomNumber.nextInt(1, 9);
                    if (gameNum1 == gameNum2 && gameNum1 != 3) {
                        gameNum2 = 3;
                    } else if (gameNum1 == gameNum2) {
                        gameNum2 = 5;
                    }
                } else {
                    if (gameWin) {
                        menuStateEnum = MenuStateEnum.GAME_CELEBRATE;
                        gameWinCount += 1;
                    } else {
                        menuStateEnum = MenuStateEnum.GAME_SAD;
                    }
                    gameCount += 1;
                }

                if (gameCount == 5) {
                    if (gameWinCount >= 3) {
                        menuStateEnum = MenuStateEnum.GAME_WIN;
                        if (happy < 4) {
                            happy++;
                            if (alertReason == AlertReason.NO_HAPPY) {
                                alert = false;
                                alertReason = AlertReason.NOTHING;
                            }
                        }
                    } else {
                        menuStateEnum = MenuStateEnum.GAME_LOSS;
                    }
                    gameOver = true;
                }
                break;
            case MEDICINE:
                switch (actionPressed) {
                    case A:
                        if (menuStateEnum == MenuStateEnum.MEDICINE_NEUTRAL) {
                            menuStateEnum = MenuStateEnum.MEDICINE_SHOT;
                        } else {
                            menuStateEnum = MenuStateEnum.MEDICINE_NEUTRAL;
                        }
                        break;
                    case B:
                        if (menuStateEnum == MenuStateEnum.MEDICINE_SHOT) {
                            if (sick) {
                                medicated = true;
                                sickCount--;
                                if (sickCount <= 0) {
                                    sickCount = 0;
                                    sick = false;
                                    if (alertReason == AlertReason.SICK) {
                                        alert = false;
                                        alertReason = AlertReason.NOTHING;
                                    }
                                }
                            } else {
                                refusingMedication = true;
                            }
                            changeMenu(CurrentMenu.MAIN);
                        }
                        break;
                    case C:
                        changeMenu(CurrentMenu.MAIN);
                }
                break;
            case CLEAN:
                switch (actionPressed) {
                    case A:
                        if (menuStateEnum == MenuStateEnum.CLEAN_NEUTRAL) {
                            menuStateEnum = MenuStateEnum.CLEAN_DUCK;
                        } else {
                            menuStateEnum = MenuStateEnum.CLEAN_NEUTRAL;
                        }
                        break;
                    case B:
                        if (menuStateEnum == MenuStateEnum.CLEAN_DUCK) {
                            cleaned = true;
                            poop = false;
                            if (alertReason == AlertReason.POOP) {
                                alert = false;
                                alertReason = AlertReason.NOTHING;
                            }
                            changeMenu(CurrentMenu.MAIN);
                        }
                        break;
                    case C:
                        changeMenu(CurrentMenu.MAIN);
                }
                break;
            case SCALE:
                switch (actionPressed) {
                    case A, B:
                        if (menuStateEnum == MenuStateEnum.SCALE_NORMAL) {
                            menuStateEnum = MenuStateEnum.SCALE_DISCIPLINE;
                        } else if (menuStateEnum == MenuStateEnum.SCALE_DISCIPLINE) {
                            menuStateEnum = MenuStateEnum.SCALE_HUNGER;
                        } else if (menuStateEnum == MenuStateEnum.SCALE_HUNGER) {
                            menuStateEnum = MenuStateEnum.SCALE_HAPPY;
                        } else if (menuStateEnum == MenuStateEnum.SCALE_HAPPY) {
                            menuStateEnum = MenuStateEnum.SCALE_NORMAL;
                        }
                        break;
                    case C:
                        changeMenu(CurrentMenu.MAIN);
                        break;
                }
                break;
            case SCOLD:
                switch (actionPressed) {
                    case A:
                        if (menuStateEnum == MenuStateEnum.SCOLD_NEUTRAL) {
                            menuStateEnum = MenuStateEnum.SCOLD_SCOLD;
                        } else {
                            menuStateEnum = MenuStateEnum.SCOLD_NEUTRAL;
                        }
                        break;
                    case B:
                        if (menuStateEnum == MenuStateEnum.SCOLD_SCOLD) {
                            if (discipline != 4) {
                                discipline++;
                            }
                            scolded = true;
                            if (alert && alertReason == AlertReason.TROLL) {
                                alert = false;
                                alertReason = AlertReason.NOTHING;
                            }
                            changeMenu(CurrentMenu.MAIN);
                        }
                        break;
                    case C:
                        changeMenu(CurrentMenu.MAIN);
                }
        }
    }

    public GameState getGameState() {
        return new GameState(currentlySelected, currentMenu, new MenuState(
                menuStateEnum, alert, eating, decliningToEat, lightOn, sleeping, gameNum1, gameNum2, gameCount, gameShow, gameWinCount, poop, sick, medicated, refusingMedication, cleaned, new Stats(hunger, happy, discipline, age), scolded
        ));
    }
}
