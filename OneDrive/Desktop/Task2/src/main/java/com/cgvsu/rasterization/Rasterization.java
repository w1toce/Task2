package com.cgvsu.rasterization;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.PixelWriter;
import javafx.scene.paint.Color;

public class Rasterization {

    public static void drawRectangle(
            final GraphicsContext graphicsContext,
            final int x, final int y,
            final int width, final int height,
            final Color color)
    {
        final PixelWriter pixelWriter = graphicsContext.getPixelWriter();

        for (int row = y; row < y + height; ++row)
            for (int col = x; col < x + width; ++col)
                pixelWriter.setColor(col, row, color);
    }

    /**
     * Рисует дугу окружности с интерполяцией цвета от startColor до endColor.
     *
     * @param graphicsContext контекст графики для рисования
     * @param centerX координата X центра окружности
     * @param centerY координата Y центра окружности
     * @param radius радиус окружности
     * @param startAngle угол начала дуги (в градусах, 0° - вправо)
     * @param endAngle угол конца дуги (в градусах)
     * @param startColor цвет в начале дуги
     * @param endColor цвет в конце дуги
     */
    public static void drawArcWithColorInterpolation(
            final GraphicsContext graphicsContext,
            final double centerX,
            final double centerY,
            final double radius,
            final double startAngle,
            final double endAngle,
            final Color startColor,
            final Color endColor)
    {
        final PixelWriter pixelWriter = graphicsContext.getPixelWriter();
        
        // Нормализируем углы
        double start = startAngle % 360;
        double end = endAngle % 360;
        
        // Обработка случая, когда конец меньше начала
        if (end < start) {
            end += 360;
        }
        
        final double angleRange = end - start;
        
        // Параметры окружности для алгоритма
        int x = (int) radius;
        int y = 0;
        int decisionParameter = 3 - 2 * (int) radius;
        
 
        while (x >= y) {
            double[] octants = {
                Math.atan2(y, x) * 180 / Math.PI,      // 0°
                Math.atan2(x, y) * 180 / Math.PI + 90, // 90°
                Math.atan2(x, -y) * 180 / Math.PI + 90,// 180°
                Math.atan2(-y, x) * 180 / Math.PI + 180// 270°
            };
            
            drawArcPoint(pixelWriter, centerX, centerY, x, y, start, end, angleRange, startColor, endColor);
            drawArcPoint(pixelWriter, centerX, centerY, y, x, start, end, angleRange, startColor, endColor);
            drawArcPoint(pixelWriter, centerX, centerY, -y, x, start, end, angleRange, startColor, endColor);
            drawArcPoint(pixelWriter, centerX, centerY, -x, y, start, end, angleRange, startColor, endColor);
            drawArcPoint(pixelWriter, centerX, centerY, -x, -y, start, end, angleRange, startColor, endColor);
            drawArcPoint(pixelWriter, centerX, centerY, -y, -x, start, end, angleRange, startColor, endColor);
            drawArcPoint(pixelWriter, centerX, centerY, y, -x, start, end, angleRange, startColor, endColor);
            drawArcPoint(pixelWriter, centerX, centerY, x, -y, start, end, angleRange, startColor, endColor);
            
            if (decisionParameter < 0) {
                decisionParameter = decisionParameter + 4 * y + 6;
            } else {
                decisionParameter = decisionParameter + 4 * (y - x) + 10;
                x--;
            }
            y++;
        }
    }
    
    /**
     * Вспомогательный метод для рисования точки дуги с учётом углов и интерполяции цвета.
     */
    private static void drawArcPoint(
            final PixelWriter pixelWriter,
            final double centerX,
            final double centerY,
            final double x,
            final double y,
            final double startAngle,
            final double endAngle,
            final double angleRange,
            final Color startColor,
            final Color endColor)
    {
        final double pointX = centerX + x;
        final double pointY = centerY + y;
        
        // Вычисляем угол точки (в градусах)
        double angle = Math.atan2(y, x) * 180 / Math.PI;
        if (angle < 0) {
            angle += 360;
        }
        
        boolean inArc = false;
        if (startAngle <= endAngle) {
            inArc = angle >= startAngle && angle <= endAngle;
        } else {
            inArc = angle >= startAngle || angle <= endAngle;
        }
        
        if (inArc) {
            double normalizedAngle = angle - startAngle;
            if (normalizedAngle < 0) {
                normalizedAngle += 360;
            }
            double t = normalizedAngle / angleRange;
            t = Math.max(0, Math.min(1, t));
            
            Color interpolatedColor = interpolateColor(startColor, endColor, t);

            pixelWriter.setColor((int) pointX, (int) pointY, interpolatedColor);
        }
    }
    
    /**
     * Линейная интерполяция между двумя цветами.
     *
     * @param color1 первый цвет
     * @param color2 второй цвет
     * @param t коэффициент интерполяции (0 = color1, 1 = color2)
     * @return интерполированный цвет
     */
    private static Color interpolateColor(final Color color1, final Color color2, final double t) {
        return new Color(
                color1.getRed() + (color2.getRed() - color1.getRed()) * t,
                color1.getGreen() + (color2.getGreen() - color1.getGreen()) * t,
                color1.getBlue() + (color2.getBlue() - color1.getBlue()) * t,
                color1.getOpacity() + (color2.getOpacity() - color1.getOpacity()) * t
        );
    }
}
