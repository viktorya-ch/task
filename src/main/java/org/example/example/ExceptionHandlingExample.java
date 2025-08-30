package org.example.example;

import org.example.exception.NegativeNumberException;
import org.example.exception.TooLargeNumberException;

public class ExceptionHandlingExample {

    public static int processPositiveNumber(int number, int maxValue)
            throws NegativeNumberException, TooLargeNumberException {
        if (number < 0) {
            throw new NegativeNumberException(" Число " + number + " не может быть отрицательным ");
        }
        if (number > maxValue) {
            throw new TooLargeNumberException(" Число " + number + " превышает максимальное значение " + maxValue);
        }
        return number;
    }
}
