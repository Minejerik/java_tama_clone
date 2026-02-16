package dev.minejerik.tama.displays;

import dev.minejerik.tama.Game;
import dev.minejerik.tama.records.PeriodicUpdate;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public abstract class Display {

    public Game game;

    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

    public Display(Game gameGiven) {
        game = gameGiven;
        startChecking();
    }

    public void close() {
        scheduler.shutdownNow();
    }

    public void startChecking() {
        final Runnable checker = () -> {
            PeriodicUpdate periodicUpdate = game.updatePeriodic();
            periodicResult(periodicUpdate);
        };
        scheduler.scheduleAtFixedRate(checker, 30, 30, TimeUnit.SECONDS);
    }

    public abstract void startGame();

    public abstract void periodicResult(PeriodicUpdate periodicUpdate);
}
