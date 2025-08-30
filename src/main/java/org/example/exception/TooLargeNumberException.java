package org.example.exception;

public class TooLargeNumberException extends Exception {
    private int value;
    private int maxValue;

    public TooLargeNumberException(int value, int maxValue) {
        this.value = value;
        this.maxValue = maxValue;
    }

    public TooLargeNumberException(String massege) {
        super(massege);
    }

    public int getValue() {
        return value;
    }

    public int getMaxValue() {
        return maxValue;
    }
}