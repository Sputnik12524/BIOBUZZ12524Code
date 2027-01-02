package org.firstinspires.ftc.teamcode.util;

/*
! Класс специально создан наставником для работы с JUnit !
! В коде нигде не используется !
*/
public class ShooterLogic {

    // Энкодер нашего мотора выдаёт 28 тиков за один оборот.
    private static final double TICKS_PER_REV = 28.0;

    // В Shooter.getVelocityUpper() скорость берётся из shooterRight.getVelocity().
    // Здесь скорость в тиках за секунду передаётся числом.
    // Например, 280 тиков в секунду соответствуют 10 оборотам в секунду.
    public static double convertTicksToRPS(double ticksPerSecond) {
        return ticksPerSecond / TICKS_PER_REV;
    }

    // У нас нет доступа к моторам, поэтому в метод передаем просто числа - currenVelo, targetVelo
    // Оба аргумента передавай в оборотах в секунду
    public static boolean isSpinUp(double currentVelo, double targetVelo) {
        // перенеси сюда логику метода isSpinUp из шутера, адаптировав под новые аргументы
        // не забудь взять DELTA_VELOCITY из класса Shooter
        return false;
    }

    // Самостоятельно по аналогии напиши здесь метод shotPollens(),
    // сейчас он реализован в классе Shooter
    // Он определяет по просадке, что мы выстрелили шаром
    // Помни, что моторов нет, надо передать значение скорости извне
}
