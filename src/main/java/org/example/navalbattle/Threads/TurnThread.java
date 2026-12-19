package org.example.navalbattle.Threads;

import javafx.application.Platform;
import javafx.util.Duration;

/**
 * Clase TurnThread.
 */
public class TurnThread extends Thread {

    private final int delayMillis;
    private final Runnable task;

    /**
     * Turn thread.
     * @param delay parámetro delay
     * @param task parámetro task
     */
    public TurnThread(Duration delay, Runnable task) {
        this.delayMillis = (int) delay.toMillis();
        this.task = task;
        setDaemon(true);
    }

    @Override
    /**
     * Run.
     */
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
