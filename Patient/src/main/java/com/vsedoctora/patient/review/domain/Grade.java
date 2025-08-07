package com.vsedoctora.patient.review.domain;

public enum Grade {
    SO_BAD(1),
    BAD(2),
    NORMAL(3),
    GOOD(4),
    PERFECT(5);
    private final int value;

    Grade(int value) {
        this.value = value;
    }

    public Integer getValue() {
        return value;
    }

    public static Grade fromValue(int value) {
        for (Grade grade : Grade.values()) {
            if (grade.getValue() == value) {
                return grade;
            }
        }
        throw new IllegalArgumentException("Некорректное значение: " + value);
    }
}
