package com.example.lb2.controller;

import com.example.lb2.viewmodel.GameViewModel;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.shape.Circle;
import javafx.beans.binding.Bindings;

import java.net.URL;
import java.util.ResourceBundle;

public class GameController implements Initializable {

    @FXML private Pane gamePane;
    @FXML private Circle ball;
    @FXML private Label scoreLabel;
    @FXML private Label statusLabel;
    @FXML private Button resetButton;

    private GameViewModel viewModel;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        viewModel = new GameViewModel();

        ball.centerXProperty().bind(viewModel.ballXProperty());
        ball.centerYProperty().bind(viewModel.ballYProperty());
        scoreLabel.textProperty().bind(Bindings.concat("🎯 Счет: ", viewModel.scoreProperty()));
        statusLabel.textProperty().bind(viewModel.statusTextProperty());

        ball.setOnMouseClicked(event -> {
            if (event.getClickCount() == 1) {
                double clickX = event.getX();
                double clickY = event.getY();
                viewModel.handleHit(clickX, clickY);
            }
        });

        gamePane.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2) {
                viewModel.togglePause();
            }
        });

        ball.setOnMouseMoved(event -> {
            double mouseX = event.getX();
            double mouseY = event.getY();
            viewModel.handleMouseMove(mouseX, mouseY);
        });

        resetButton.setOnAction(event -> {
            viewModel.resetGame();
        });

        gamePane.widthProperty().addListener((obs, oldVal, newVal) -> {
            viewModel.setFieldSize(newVal.doubleValue(), gamePane.getHeight());
        });

        gamePane.heightProperty().addListener((obs, oldVal, newVal) -> {
            viewModel.setFieldSize(gamePane.getWidth(), newVal.doubleValue());
        });

        viewModel.setFieldSize(gamePane.getWidth(), gamePane.getHeight());
    }
}