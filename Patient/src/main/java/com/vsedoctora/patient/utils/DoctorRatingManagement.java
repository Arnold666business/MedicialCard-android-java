package com.vsedoctora.patient.utils;

import java.util.List;

public class DoctorRatingManagement {
    private DoctorRatingManagement(){}
    public static double calculateBayesianRating(List<Integer> ratings, double C) {
        int m = 5;
        if (ratings == null || ratings.isEmpty()) {
            return C;
        }
        int v = ratings.size();
        int sum = 0;
        for (int rating : ratings) {
            if (rating < 1 || rating > 5) {
                throw new IllegalArgumentException("Оценка должна быть от 1 до 5");
            }
            sum += rating;
        }
        double R_avg = (double) sum / v;
        return (v / (double)(v + m)) * R_avg + (m / (double)(v + m)) * C;
    }
}
