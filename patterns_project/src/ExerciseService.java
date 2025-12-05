package services;

import models.Lesson;
import patterns.factory.Exercise;

import java.util.ArrayList;
import java.util.List;

public class ExerciseService {

    public List<Exercise> getExercisesForLesson(Lesson lesson) {
        if (lesson == null || lesson.getExercises() == null) {
            return new ArrayList<>();
        }
        return new ArrayList<>(lesson.getExercises());
    }
}
