package com.example.lb2.viewmodel;

import com.example.lb2.model.GameModel;
import javafx.beans.property.*;
import javafx.application.Platform;

public class GameViewModel {
    private final GameModel model;
    private final IntegerProperty score;
    private final BooleanProperty gameActive;
    private final DoubleProperty ballX;
    private final DoubleProperty ballY;
    private final StringProperty statusText;

    public GameViewModel() {
        model = new GameModel();

        score = new SimpleIntegerProperty();
        gameActive = new SimpleBooleanProperty();
        ballX = new SimpleDoubleProperty();
        ballY = new SimpleDoubleProperty();
        statusText = new SimpleStringProperty("Игра активна 🎮");

        score.bind(model.scoreProperty());
        gameActive.bind(model.gameActiveProperty());
        ballX.bind(model.ballXProperty());
        ballY.bind(model.ballYProperty());

        gameActive.addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                statusText.set("Игра активна 🎮");
            } else {
                statusText.set("⏸️ Пауза (двойной клик)");
            }
        });

        model.startTimer(0, 50, () -> {
            Platform.runLater(() -> {
                model.moveBall();
            });
        });
    }

    public IntegerProperty scoreProperty() { return score; }
    public BooleanProperty gameActiveProperty() { return gameActive; }
    public DoubleProperty ballXProperty() { return ballX; }
    public DoubleProperty ballYProperty() { return ballY; }
    public StringProperty statusTextProperty() { return statusText; }

    public void handleHit(double mouseX, double mouseY) {
        if (!model.isGameActive()) return;

        if (model.checkHit(mouseX, mouseY)) {
            model.addScore();
            model.moveToRandomPosition();
            double newSpeed = Math.min(10, model.getBallSpeedX() * 1.05);
            model.setBallSpeed(newSpeed, newSpeed);
        }
    }

    public void handleMouseMove(double mouseX, double mouseY) {
        if (model.isGameActive()) {
            model.runAwayFromMouse(mouseX, mouseY);
        }
    }

    public void togglePause() {
        model.setGameActive(!model.isGameActive());
    }

    public void setFieldSize(double width, double height) {
        model.setFieldSize(width, height);
    }

    public void resetGame() {
        model.resetGame();
    }

    public void stopGame() {
        model.stopTimer();
    }

    public double getBallRadius() {
        return model.getBallRadius();
    }
}