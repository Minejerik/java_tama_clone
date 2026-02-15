package dev.minejerik.tama.records;

import dev.minejerik.tama.enums.CurrentMenu;

public record GameState(int currentSelected, CurrentMenu currentMenu, MenuState menuState) {
}
