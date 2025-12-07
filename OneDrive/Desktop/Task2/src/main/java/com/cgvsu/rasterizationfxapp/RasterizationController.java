package com.cgvsu.rasterizationfxapp;

import javafx.fxml.FXML;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.AnchorPane;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.ColorPicker;
import javafx.scene.paint.Color;

import com.cgvsu.rasterization.*;

public class RasterizationController {

    @FXML
    private AnchorPane anchorPane;
    @FXML
    private Canvas canvas;
    @FXML
    private Spinner<Integer> centerXSpinner;
    @FXML
    private Spinner<Integer> centerYSpinner;
    @FXML
    private Spinner<Integer> radiusSpinner;
    @FXML
    private Spinner<Integer> startAngleSpinner;
    @FXML
    private Spinner<Integer> endAngleSpinner;
    @FXML
    private ColorPicker startColorPicker;
    @FXML
    private ColorPicker endColorPicker;

    @FXML
    private void initialize() {
        
        centerXSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 1200, 400));
        centerYSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 800, 300));
        radiusSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(5, 300, 80));
        startAngleSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(-360, 360, 0));
        endAngleSpinner.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(-360, 720, 360));

        
        startColorPicker.setValue(Color.RED);
        endColorPicker.setValue(Color.BLUE);

        
        canvas.widthProperty().bind(anchorPane.widthProperty());
        canvas.heightProperty().bind(anchorPane.heightProperty());

        
        canvas.widthProperty().addListener((obs, oldVal, newVal) -> redraw());
        canvas.heightProperty().addListener((obs, oldVal, newVal) -> redraw());

        loadExamples();
    }

    /**
     * Обработчик кнопки "Нарисовать"
     */
    @FXML
    private void onDrawButtonClicked() {
        redraw();
    }

    /**
     * Обработчик кнопки "Очистить"
     */
    @FXML
    private void onClearButtonClicked() {
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());
    }

    /**
     * Обработчик кнопки "Примеры"
     */
    @FXML
    private void onExamplesButtonClicked() {
        loadExamples();
    }

    /**
     * Перерисовка холста на основе текущих параметров
     */
    private void redraw() {
        GraphicsContext gc = canvas.getGraphicsContext2D();

        // Очищаем холст белым цветом
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // Получаем параметры из контролей
        int centerX = centerXSpinner.getValue();
        int centerY = centerYSpinner.getValue();
        int radius = radiusSpinner.getValue();
        int startAngle = startAngleSpinner.getValue();
        int endAngle = endAngleSpinner.getValue();
        Color startColor = startColorPicker.getValue();
        Color endColor = endColorPicker.getValue();

        // Рисуем дугу
        Rasterization.drawArcWithColorInterpolation(
                gc,
                centerX, centerY,
                radius,
                startAngle, endAngle,
                startColor, endColor
        );

        gc.setFill(Color.BLACK);
        gc.fillOval(centerX - 2, centerY - 2, 4, 4);
    }

    /**
     * Загрузить примеры дуг
     */
    private void loadExamples() {
        // Очищаем холст
        GraphicsContext gc = canvas.getGraphicsContext2D();
        gc.setFill(Color.WHITE);
        gc.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // Полная окружность с градиентом красный -> синий
        Rasterization.drawArcWithColorInterpolation(
                gc, 150, 150, 80, 0, 360, Color.RED, Color.BLUE
        );

        // Полукруг с градиентом зелёный -> жёлтый
        Rasterization.drawArcWithColorInterpolation(
                gc, 350, 150, 80, 0, 180, Color.GREEN, Color.YELLOW
        );

        // Четверть круга с градиентом оранжевый -> фиолетовый
        Rasterization.drawArcWithColorInterpolation(
                gc, 550, 150, 80, 0, 90, Color.ORANGE, Color.PURPLE
        );

        // Дуга 45-225° с градиентом чёрный -> белый
        Rasterization.drawArcWithColorInterpolation(
                gc, 150, 350, 80, 45, 225, Color.BLACK, Color.WHITE
        );

        // Две концентрические окружности
        Rasterization.drawArcWithColorInterpolation(
                gc, 350, 350, 50, 0, 360, Color.MAGENTA, Color.CYAN
        );
        Rasterization.drawArcWithColorInterpolation(
                gc, 350, 350, 80, 0, 360, Color.CYAN, Color.MAGENTA
        );

        // Спираль из нескольких дуг
        for (int i = 0; i < 3; i++) {
            int startAng = i * 120;
            int endAng = (i + 1) * 120;
            Rasterization.drawArcWithColorInterpolation(
                    gc, 550, 350, 50 + i * 20, startAng, endAng,
                    Color.hsb(i * 120, 1, 1),
                    Color.hsb((i + 1) * 120, 1, 1)
            );
        }

        // Прямоугольник (заполненный)
        Rasterization.drawRectangle(gc, 120, 500, 120, 80, Color.LIGHTBLUE);

        // Прямоугольник (заполненный вторым цветом)
        Rasterization.drawRectangle(gc, 300, 500, 120, 80, Color.LIGHTCORAL);
    }
}