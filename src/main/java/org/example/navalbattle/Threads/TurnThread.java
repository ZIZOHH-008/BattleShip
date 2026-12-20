package org.example.navalbattle.Threads;

import javafx.application.Platform;
import javafx.util.Duration;

/**
 * Class TurnThread.
 */
public class TurnThread extends Thread {

    private final int delayMillis;
    private final Runnable task;

    /**
     * Turn thread.
     * @param delay the delay value
     * @param task the task value
     */
    public TurnThread(Duration delay, Runnable task) {
        this.delayMillis = (int) delay.toMillis();
        this.task = task;
        setDaemon(true);
    }

    @Override
    /**
     * Executes the thread task.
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
