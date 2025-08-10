package lab3;

public class PlayThread extends Thread {
    private BanditModel model;
    private BanditGUI gui;
    private volatile boolean running;
    private int delay = 100; // ms

    public PlayThread(BanditModel model, BanditGUI gui) {
        this.model = model;
        this.gui = gui;
        this.running = false;
    }

    public void setRunning(boolean running) {
        this.running = running;
    }

    @Override
    public void run() {
        while (true) {
            if (running) {
                model.playRound();
                gui.update();

                try {
                    Thread.sleep(delay);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            } else {
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}