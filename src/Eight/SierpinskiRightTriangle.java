package Eight;

import javax.swing.*;
import java.awt.*;

public class SierpinskiRightTriangle extends JPanel {

    // Глубина рекурсии (на картинке изображено примерно 5-6 уровней)
    private static final int DEPTH = 6;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        // Включаем сглаживание линий для более чёткого рисунка
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2d.setColor(Color.BLACK);

        // Задаём координаты вершин большого прямоугольного треугольника
        int padding = 40;
        int size = Math.min(getWidth(), getHeight()) - 2 * padding;

        Point top = new Point(padding, padding);                 // Верхняя вершина
        Point bottomLeft = new Point(padding, padding + size);   // Прямой угол (внизу слева)
        Point bottomRight = new Point(padding + size, padding + size); // Правая вершина

        // Запускаем рекурсивное рисование
        drawTriangle(g2d, DEPTH, top, bottomLeft, bottomRight);
    }

    private void drawTriangle(Graphics2D g, int depth, Point p1, Point p2, Point p3) {
        if (depth == 0) {
            // Базовый случай: рисуем треугольник по трём точкам
            int[] xPoints = {p1.x, p2.x, p3.x};
            int[] yPoints = {p1.y, p2.y, p3.y};
            g.drawPolygon(xPoints, yPoints, 3);
        } else {
            // Находим середины сторон
            Point mid12 = getMidpoint(p1, p2);
            Point mid23 = getMidpoint(p2, p3);
            Point mid13 = getMidpoint(p1, p3);

            // Рекурсивно рисуем 3 угловых треугольника (центральный остаётся пустым)
            drawTriangle(g, depth - 1, p1, mid12, mid13);    // Верхний
            drawTriangle(g, depth - 1, mid12, p2, mid23);    // Нижний левый
            drawTriangle(g, depth - 1, mid13, mid23, p3);    // Нижний правый
        }
    }

    private Point getMidpoint(Point p1, Point p2) {
        return new Point((p1.x + p2.x) / 2, (p1.y + p2.y) / 2);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Задача 15: Треугольник Серпинского");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(600, 600);
            frame.add(new SierpinskiRightTriangle());
            frame.setLocationRelativeTo(null); // Центрируем окно на экране
            frame.setVisible(true);
        });
    }
}

