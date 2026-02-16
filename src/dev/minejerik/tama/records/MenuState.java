package dev.minejerik.tama.records;

import dev.minejerik.tama.enums.MenuStateEnum;

public record MenuState(MenuStateEnum menuStateEnum, boolean Alert, boolean Eating, boolean decliningToEat,
                        boolean lightOn, boolean sleeping, int gameNum1, int gameNum2, byte gameCount,
                        boolean gameShow, int gameWinCount, boolean poop, boolean sick, boolean medicated,
                        boolean refusingMedication, boolean cleaned) {
}
