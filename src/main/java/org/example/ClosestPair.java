package org.example;

import java.util.Arrays;

public class ClosestPairММgit checkout -b feature/select
{

    // Структура для представления точки
    public static class Point {
        int x, y;
        Point(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    // Сортировка по координате X
    public static void sortByX(Point[] points) {
        Arrays.sort(points, (a, b) -> a.x - b.x);
    }

    // Сортировка по координате Y
    public static void sortByY(Point[] points) {
        Arrays.sort(points, (a, b) -> a.y - b.y);
    }

    // Реализация алгоритма поиска ближайшей пары точек
    public static double closestPair(Point[] points) {
        Point[] pointsByY = points.clone();
        sortByX(points); // Сортировка по X
        sortByY(pointsByY); // Сортировка по Y

        return closestPairRecursive(points, pointsByY, 0, points.length - 1);
    }

    // Рекурсивный метод для поиска ближайшей пары
    private static double closestPairRecursive(Point[] points, Point[] pointsByY, int left, int right) {
        if (right - left <= 3) {
            return bruteForce(points, left, right);
        }

        int mid = (left + right) / 2;
        Point midPoint = points[mid];

        Point[] leftByY = new Point[mid - left + 1];
        Point[] rightByY = new Point[right - mid];
        int li = 0, ri = 0;

        for (int i = left; i <= right; i++) {
            if (pointsByY[i].x <= midPoint.x) {
                leftByY[li++] = pointsByY[i];
            } else {
                rightByY[ri++] = pointsByY[i];
            }
        }

        double leftMin = closestPairRecursive(points, leftByY, left, mid);
        double rightMin = closestPairRecursive(points, rightByY, mid + 1, right);

        double minDist = Math.min(leftMin, rightMin);

        Point[] strip = new Point[right - left + 1];
        int j = 0;
        for (int i = left; i <= right; i++) {
            if (Math.abs(pointsByY[i].x - midPoint.x) < minDist) {
                strip[j++] = pointsByY[i];
            }
        }

        return Math.min(minDist, stripClosest(strip, j, minDist));
    }

    // Брутфорс для малых массивов
    private static double bruteForce(Point[] points, int left, int right) {
        double min = Double.MAX_VALUE;
        for (int i = left; i < right; i++) {
            for (int j = i + 1; j <= right; j++) {
                min = Math.min(min, distance(points[i], points[j]));
            }
        }
        return min;
    }

    // Функция для вычисления расстояния между двумя точками
    private static double distance(Point p1, Point p2) {
        return Math.sqrt(Math.pow(p1.x - p2.x, 2) + Math.pow(p1.y - p2.y, 2));
    }

    // Проверка ближайших точек в "полосе"
    private static double stripClosest(Point[] strip, int size, double d) {
        double min = d;
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size && (strip[j].y - strip[i].y) < min; j++) {
                min = Math.min(min, distance(strip[i], strip[j]));
            }
        }
        return min;
    }

    // Для проверки работы алгоритма
    public static void main(String[] args) {
        Point[] points = {
                new Point(0, 0), new Point(2, 3), new Point(3, 1), new Point(5, 4), new Point(6, 6)
        };
        System.out.println("Minimum distance: " + closestPair(points));
    }
}

