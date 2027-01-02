package org.firstinspires.ftc.teamcode.util;

/*
! Класс специально создан наставником для работы с JUnit !
! В коде нигде не используется !
*/

public final class AutoSniper {
    // Везде углы в градусах, время в милисекундах.

    // Расчет ошибки при наведении
    public static double calculateError(double targetDeg, double currentDeg) {
        double error = (targetDeg - currentDeg) % 360.0;
        if (error >= 180) error -= 360;
        if (error < -180) error += 360;
        return error == 0 ? 0.0 : error;
    }

    // Метод, определяющий, навелись ли мы.
    // Наведение завершается при достижении необходимой
    // точности или по истечении отведённого времени.
    public static boolean isFinished(double errorDeg, double elapsedMs) {
        return Math.abs(errorDeg) < 2 || elapsedMs >= 2000;
    }

    // Метод вычисляет угол, под которым робот должен смотреть на цель.
    // x, y — координаты робота, goalX, goalY — координаты цели.
    // 0° — направление вправо, 90° — направление вверх.
    // Самостоятельно узнай, что такое тангенс, арктангенс и как работает Math.atan2().
    // Проверь работу метода для нескольких основных направлений.
    // Также определи, при каких аргументах метод вызывает исключение, и напиши для этого тест.
    public static double targetAngle(double x, double y, double goalX, double goalY) {
        double dx = goalX - x;
        double dy = goalY - y;
        if (dx == 0 && dy == 0) {
            throw new IllegalArgumentException("Направление к этой точке не определено");
        }
        return Math.toDegrees(Math.atan2(dy, dx));
    }
}
