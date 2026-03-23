package ru.gr0550x.math;

/*
DistanceCalculator включает статические методы
для выполнения расчетов расстояния между точками на плоскости:
distanceBetweenPoints: Рассчитать расстояние между двумя точками.
calculateMidpoint: Найти координаты середины отрезка между двумя точками.
validatePoint: Проверить корректность введённых координат точки.
round: округление до точности, заданной статической константой
*/


public class DistanceCalculator {

    public static final double PRECISION = 0.01;

    public static double distanceBetweenPoints(
            double x1, double y1,
            double x2, double y2){
        validatePoint(x1, y1);
        validatePoint(x2, y2);
        double dx = x2 - x1;
        double dy = y2 - y1;
        return round(Math.sqrt(dx * dx + dy * dy));
    }

    private static void validatePoint(double x, double y){
        if (Double.isNaN(x) || Double.isInfinite(x) ||
                Double.isNaN(y) || Double.isInfinite(y)){
            throw new IllegalArgumentException("Not valid");
        }
    }

    private static double round(double value){
        return Math.round(value / PRECISION) * PRECISION;
    }
}
