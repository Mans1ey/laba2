package com.example.lb2.model;

import javafx.beans.property.*;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class GameModel {
    private final IntegerProperty score = new SimpleIntegerProperty(0);
    private final BooleanProperty gameActive = new SimpleBooleanProperty(true);
    private final DoubleProperty ballX = new SimpleDoubleProperty();
    private final DoubleProperty ballY = new SimpleDoubleProperty();
    private final DoubleProperty ballSpeedX = new SimpleDoubleProperty();
    private final DoubleProperty ballSpeedY = new SimpleDoubleProperty();

    private Timer timer;
    private double fieldWidth = 800;
    private double fieldHeight = 600;
    private double ballRadius = 30;
    private final Random random = new Random();

    public GameModel() {
        ballX.set(fieldWidth / 2);
        ballY.set(fieldHeight / 2);
        ballSpeedX.set(3);
        ballSpeedY.set(3);
    }

    public IntegerProperty scoreProperty() { return score; }
    public BooleanProperty gameActiveProperty() { return gameActive; }
    public DoubleProperty ballXProperty() { return ballX; }
    public DoubleProperty ballYProperty() { return ballY; }

    public int getScore() { return score.get(); }
    public void addScore() { score.set(score.get() + 1); }

    public boolean isGameActive() { return gameActive.get(); }
    public void setGameActive(boolean active) { gameActive.set(active); }

    public double getBallX() { return ballX.get(); }
    public double getBallY() { return ballY.get(); }

    public double getBallSpeedX() { return ballSpeedX.get(); }
    public double getBallSpeedY() { return ballSpeedY.get(); }
    public void setBallSpeed(double x, double y) {
        ballSpeedX.set(x);
        ballSpeedY.set(y);
    }

    public void setFieldSize(double width, double height) {
        this.fieldWidth = width;
        this.fieldHeight = height;
    }

    public double getBallRadius() { return ballRadius; }

    public void moveBall() {
        if (!gameActive.get()) return;

        double newX = ballX.get() + ballSpeedX.get();
        double newY = ballY.get() + ballSpeedY.get();

        if (newX - ballRadius <= 0) {
            newX = ballRadius;
            ballSpeedX.set(-ballSpeedX.get());
        }
        if (newX + ballRadius >= fieldWidth) {
            newX = fieldWidth - ballRadius;
            ballSpeedX.set(-ballSpeedX.get());
        }
        if (newY - ballRadius <= 0) {
            newY = ballRadius;
            ballSpeedY.set(-ballSpeedY.get());
        }
        if (newY + ballRadius >= fieldHeight) {
            newY = fieldHeight - ballRadius;
            ballSpeedY.set(-ballSpeedY.get());
        }

        ballX.set(newX);
        ballY.set(newY);
    }

    public boolean checkHit(double mouseX, double mouseY) {
        double dx = mouseX - ballX.get();
        double dy = mouseY - ballY.get();
        double distance = Math.sqrt(dx * dx + dy * dy);
        return distance <= ballRadius;
    }

    public void startTimer(int delay, int period, Runnable onTick) {
        if (timer != null) {
            timer.cancel();
        }
        timer = new Timer("GameTimer", true);
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                if (gameActive.get()) {
                    onTick.run();
                }
            }
        };
        timer.schedule(task, delay, period);
    }

    public void stopTimer() {
        if (timer != null) {
            timer.cancel();
            timer = null;
        }
    }

    public void runAwayFromMouse(double mouseX, double mouseY) {
        if (!gameActive.get()) return;

        double dx = ballX.get() - mouseX;
        double dy = ballY.get() - mouseY;
        double distance = Math.sqrt(dx * dx + dy * dy);

        if (distance < 100 && distance > 0) {
            double force = (100 - distance) / 100 * 5;
            double normX = dx / distance;
            double normY = dy / distance;

            double newSpeedX = ballSpeedX.get() + normX * force;
            double newSpeedY = ballSpeedY.get() + normY * force;

            double maxSpeed = 10;
            newSpeedX = Math.min(maxSpeed, Math.max(-maxSpeed, newSpeedX));
            newSpeedY = Math.min(maxSpeed, Math.max(-maxSpeed, newSpeedY));

            ballSpeedX.set(newSpeedX);
            ballSpeedY.set(newSpeedY);
        }
    }

    public void moveToRandomPosition() {
        double newX = ballRadius + random.nextDouble() * (fieldWidth - 2 * ballRadius);
        double newY = ballRadius + random.nextDouble() * (fieldHeight - 2 * ballRadius);
        ballX.set(newX);
        ballY.set(newY);
    }

    public void resetGame() {
        score.set(0);
        gameActive.set(true);
        ballX.set(fieldWidth / 2);
        ballY.set(fieldHeight / 2);
        ballSpeedX.set(3);
        ballSpeedY.set(3);
    }
}