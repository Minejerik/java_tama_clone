package dev.minejerik.tama.records;

import dev.minejerik.tama.enums.MenuStateEnum;

public record MenuState(MenuStateEnum menuStateEnum, boolean Alert, boolean Eating, boolean decliningToEat,
                        boolean lightOn, boolean sleeping, byte gameNum1, byte gameNum2, byte gameCount,
                        boolean gameShow) {
}
