package dev.minejerik.tama;
import dev.minejerik.tama.enums.CurrentMenu;
import dev.minejerik.tama.enums.MenuState;

public record GameState(int currentSelected, CurrentMenu currentMenu, MenuState menuState) {
}
