package org.example.navalbattle.Threads;

import javafx.application.Platform;
import javafx.util.Duration;

public class TurnThread extends Thread {

    private final int delayMillis;
    private final Runnable task;

    public TurnThread(Duration delay, Runnable task) {
        this.delayMillis = (int) delay.toMillis();
        this.task = task;
        setDaemon(true);
    }

    @Override
    public void run() {
        try {
            sleep(delayMillis);

        } catch (InterruptedException exception) {
            interrupt();
            return;
        }
        Platform.runLater(task);
    }
}
