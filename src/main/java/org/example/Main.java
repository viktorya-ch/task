package org.example;

import org.example.example.ExceptionHandlingExample;
import org.example.exception.NegativeNumberException;
import org.example.exception.TooLargeNumberException;

public class Main {
    public static void main(String[] args) {
        try {
            int result = ExceptionHandlingExample.processPositiveNumber(-5, 100);
            System.out.println(" Результат: " + result);
        } catch (
                NegativeNumberException e) {
            System.out.println(" Ошибка " + e.getMessage());
        } catch (
                TooLargeNumberException e) {
            System.out.println(" Ошибка " + e.getMessage() + ". Значение: " + e.getValue() + ", максимум: " + e.getMaxValue());
        } finally {
            System.out.println(" Блок finally выполняется всегда ");

        }
        try {
            int result = ExceptionHandlingExample.processPositiveNumber(150, 100);
            System.out.println(" Результат " + result);
        } catch (NegativeNumberException | TooLargeNumberException e) {
            System.out.println(" Поймано исключение " + e.getMessage());
            if (e instanceof TooLargeNumberException) {
                TooLargeNumberException tlne = (TooLargeNumberException) e;
                System.out.println(" Значение: " + tlne.getValue() + " максимум: " + tlne.getMaxValue());
            }
        }

        try {
            int result = ExceptionHandlingExample.processPositiveNumber(42, 100);
            System.out.println(" Результат " + result);
        } catch (NegativeNumberException | TooLargeNumberException e) {
            System.out.println(" Ошибка: " + e.getMessage());
        }
    }

}