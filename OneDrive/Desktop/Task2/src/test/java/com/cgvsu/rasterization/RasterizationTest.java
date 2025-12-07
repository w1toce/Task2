package com.cgvsu.rasterization;

import javafx.application.Platform;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Тесты для класса Rasterization")
class RasterizationTest {

    private static GraphicsContext graphicsContext;

    @BeforeAll
    static void setUp() {
        // Инициализируем JavaFX для работы с тестами
        try {
            Platform.startup(() -> {});
        } catch (Exception e) {
            // Platform уже инициализирована
        }

        Canvas canvas = new Canvas(800, 600);
        graphicsContext = canvas.getGraphicsContext2D();
    }

    @Test
    @DisplayName("Рисование прямоугольника с корректными параметрами")
    void testDrawRectangle() {
        assertDoesNotThrow(() -> {
            Rasterization.drawRectangle(graphicsContext, 10, 10, 100, 50, Color.RED);
        });
    }

    @Test
    @DisplayName("Рисование прямоугольника с нулевыми координатами")
    void testDrawRectangleAtOrigin() {
        assertDoesNotThrow(() -> {
            Rasterization.drawRectangle(graphicsContext, 0, 0, 50, 50, Color.BLUE);
        });
    }

    @Test
    @DisplayName("Рисование прямоугольника с большими размерами")
    void testDrawLargeRectangle() {
        assertDoesNotThrow(() -> {
            Rasterization.drawRectangle(graphicsContext, 100, 100, 600, 400, Color.GREEN);
        });
    }

    @Test
    @DisplayName("Рисование дуги окружности - полная окружность")
    void testDrawArcFullCircle() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    200, 200, 50,
                    0, 360,
                    Color.RED, Color.BLUE
            );
        });
    }

    @Test
    @DisplayName("Рисование дуги окружности - полукруг (0-180°)")
    void testDrawArcHalfCircle180() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    400, 150, 80,
                    0, 180,
                    Color.GREEN, Color.YELLOW
            );
        });
    }

    @Test
    @DisplayName("Рисование дуги окружности - четверть круга (0-90°)")
    void testDrawArcQuarterCircle() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    100, 100, 60,
                    0, 90,
                    Color.RED, Color.GREEN
            );
        });
    }

    @Test
    @DisplayName("Рисование дуги окружности - произвольный диапазон углов (45-225°)")
    void testDrawArcCustomAngleRange() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    300, 300, 70,
                    45, 225,
                    Color.MAGENTA, Color.CYAN
            );
        });
    }

    @Test
    @DisplayName("Рисование дуги окружности - малый радиус")
    void testDrawArcSmallRadius() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    150, 150, 5,
                    0, 360,
                    Color.BLACK, Color.WHITE
            );
        });
    }

    @Test
    @DisplayName("Рисование дуги окружности - большой радиус")
    void testDrawArcLargeRadius() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    400, 300, 150,
                    0, 360,
                    Color.ORANGE, Color.PURPLE
            );
        });
    }

    @Test
    @DisplayName("Рисование дуги окружности - разные цвета с прозрачностью")
    void testDrawArcWithTransparency() {
        assertDoesNotThrow(() -> {
            Color startColor = new Color(1, 0, 0, 0.5); // Полупрозрачный красный
            Color endColor = new Color(0, 0, 1, 0.8);   // Полупрозрачный синий
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    500, 400, 60,
                    0, 360,
                    startColor, endColor
            );
        });
    }

    @Test
    @DisplayName("Рисование дуги окружности - отрицательные углы")
    void testDrawArcNegativeAngles() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    250, 250, 50,
                    -90, 90,
                    Color.RED, Color.BLUE
            );
        });
    }

    @Test
    @DisplayName("Рисование дуги окружности - углы больше 360°")
    void testDrawArcAnglesOver360() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    350, 200, 55,
                    0, 450,
                    Color.GREEN, Color.YELLOW
            );
        });
    }

    @Test
    @DisplayName("Рисование дуги окружности - граничный случай (одна точка)")
    void testDrawArcSingleAngle() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    200, 200, 40,
                    45, 45,
                    Color.RED, Color.RED
            );
        });
    }

    @Test
    @DisplayName("Рисование дуги окружности - центр в углу экрана")
    void testDrawArcCenterAtCorner() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    10, 10, 30,
                    0, 360,
                    Color.RED, Color.BLUE
            );
        });
    }

    @Test
    @DisplayName("Рисование дуги окружности - несколько дуг разных цветов")
    void testDrawMultipleArcs() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(graphicsContext, 200, 200, 40, 0, 90, Color.RED, Color.GREEN);
            Rasterization.drawArcWithColorInterpolation(graphicsContext, 200, 200, 40, 90, 180, Color.GREEN, Color.BLUE);
            Rasterization.drawArcWithColorInterpolation(graphicsContext, 200, 200, 40, 180, 270, Color.BLUE, Color.YELLOW);
            Rasterization.drawArcWithColorInterpolation(graphicsContext, 200, 200, 40, 270, 360, Color.YELLOW, Color.RED);
        });
    }

    // ========== ГРАНИЧНЫЕ И СПЕЦИАЛЬНЫЕ СЛУЧАИ ==========

    @Test
    @DisplayName("Граница: очень маленький радиус (1 пиксель)")
    void testDrawArcVerySmallRadius() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    100, 100, 1,
                    0, 360,
                    Color.BLACK, Color.WHITE
            );
        });
    }

    @Test
    @DisplayName("Граница: очень большой радиус (600 пикселей)")
    void testDrawArcVeryLargeRadius() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    400, 300, 600,
                    0, 90,
                    Color.RED, Color.BLUE
            );
        });
    }

    @Test
    @DisplayName("Граница: центр за границами холста")
    void testDrawArcCenterOutsideCanvas() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    -100, -100, 150,
                    0, 360,
                    Color.RED, Color.GREEN
            );
        });
    }

    @Test
    @DisplayName("Граница: флотирующие координаты центра")
    void testDrawArcFloatCoordinates() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    200.5, 150.7, 45.3,
                    0, 180,
                    Color.MAGENTA, Color.CYAN
            );
        });
    }

    @Test
    @DisplayName("Граница: совпадающие углы (точка, а не дуга)")
    void testDrawArcZeroAngle() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    200, 200, 50,
                    90, 90,
                    Color.RED, Color.BLUE
            );
        });
    }

    @Test
    @DisplayName("Граница: полный оборот (0° → 720°)")
    void testDrawArcDoubleRotation() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    300, 300, 60,
                    0, 720,
                    Color.BLUE, Color.RED
            );
        });
    }

    @Test
    @DisplayName("Граница: обратное направление углов (360° → 0°)")
    void testDrawArcReverseAngleDirection() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    250, 250, 50,
                    360, 0,
                    Color.GREEN, Color.YELLOW
            );
        });
    }

    @Test
    @DisplayName("Граница: большие отрицательные углы (-450° → -90°)")
    void testDrawArcLargeNegativeAngles() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    200, 200, 55,
                    -450, -90,
                    Color.ORANGE, Color.PURPLE
            );
        });
    }

    @Test
    @DisplayName("Граница: смешанные положительные и отрицательные углы (-45° → 90°)")
    void testDrawArcMixedSignAngles() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    350, 200, 65,
                    -45, 90,
                    Color.RED, Color.CYAN
            );
        });
    }

    @Test
    @DisplayName("Граница: монохромная интерполяция (начальный и конечный цвет одинаковые)")
    void testDrawArcSameColor() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    200, 200, 50,
                    0, 360,
                    Color.RED, Color.RED
            );
        });
    }

    @Test
    @DisplayName("Граница: чёрный и белый цвета")
    void testDrawArcBlackWhiteGradient() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    400, 200, 70,
                    0, 270,
                    Color.BLACK, Color.WHITE
            );
        });
    }

    @Test
    @DisplayName("Граница: полностью прозрачные цвета")
    void testDrawArcFullyTransparent() {
        assertDoesNotThrow(() -> {
            Color transparent1 = new Color(1, 0, 0, 0); // Полностью прозрачный красный
            Color transparent2 = new Color(0, 0, 1, 0); // Полностью прозрачный синий
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    300, 300, 50,
                    0, 360,
                    transparent1, transparent2
            );
        });
    }

    @Test
    @DisplayName("Граница: очень узкий сегмент дуги (1°)")
    void testDrawArcVeryNarrowSegment() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    200, 200, 60,
                    45, 46,
                    Color.RED, Color.BLUE
            );
        });
    }

    @Test
    @DisplayName("Граница: маленький сегмент (2°)")
    void testDrawArcSmallSegment() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    300, 300, 70,
                    180, 182,
                    Color.GREEN, Color.YELLOW
            );
        });
    }

    @Test
    @DisplayName("Граница: дуга в разных квадрантах - сверху слева и снизу справа")
    void testDrawArcDiagonalQuadrants() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    400, 300, 80,
                    135, 315,
                    Color.MAGENTA, Color.GREEN
            );
        });
    }

    @Test
    @DisplayName("Граница: серия дуг увеличивающихся радиусов")
    void testDrawArcConcentricCircles() {
        assertDoesNotThrow(() -> {
            int centerX = 400, centerY = 300;
            for (int radius = 10; radius <= 100; radius += 20) {
                Rasterization.drawArcWithColorInterpolation(
                        graphicsContext,
                        centerX, centerY, radius,
                        0, 360,
                        Color.hsb(radius * 3.6, 1, 1), // Меняющийся цвет в зависимости от радиуса
                        Color.hsb((radius + 20) * 3.6, 1, 1)
                );
            }
        });
    }

    @Test
    @DisplayName("Граница: дуги на границе холста (координаты из диапазона 0-800, 0-600)")
    void testDrawArcEdgesOfCanvas() {
        assertDoesNotThrow(() -> {
            // Верхний левый угол
            Rasterization.drawArcWithColorInterpolation(graphicsContext, 0, 0, 50, 0, 90, Color.RED, Color.GREEN);
            // Верхний правый угол
            Rasterization.drawArcWithColorInterpolation(graphicsContext, 800, 0, 50, 90, 180, Color.GREEN, Color.BLUE);
            // Нижний правый угол
            Rasterization.drawArcWithColorInterpolation(graphicsContext, 800, 600, 50, 180, 270, Color.BLUE, Color.YELLOW);
            // Нижний левый угол
            Rasterization.drawArcWithColorInterpolation(graphicsContext, 0, 600, 50, 270, 360, Color.YELLOW, Color.RED);
        });
    }

    @Test
    @DisplayName("Граница: интерполяция между контрастными цветами")
    void testDrawArcHighContrastColors() {
        assertDoesNotThrow(() -> {
            Rasterization.drawArcWithColorInterpolation(
                    graphicsContext,
                    500, 400, 75,
                    0, 360,
                    Color.web("#FF0000"), // Яркий красный
                    Color.web("#00FF00")  // Яркий зелёный
            );
        });
    }
}
