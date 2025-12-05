package data;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import models.Language;
import models.Lesson;
import patterns.factory.DefaultExerciseFactory;
import patterns.factory.Exercise;
import patterns.factory.ExerciseFactory;

public class SampleLessons {

    public static List<Lesson> createEnglishA1Lessons() {
        ExerciseFactory factory = new DefaultExerciseFactory();
        List<Lesson> lessons = new ArrayList<>();

        // Lesson 1: Basic greetings
        List<Exercise> lesson1Exercises = new ArrayList<>();
        lesson1Exercises.add(
                factory.createTranslate("Hello", "Привет")
        );
        lesson1Exercises.add(
                factory.createTranslate("Good morning", "Доброе утро")
        );
        lesson1Exercises.add(
                factory.createMultipleChoice(
                        "Как перевести 'Thank you'?",
                        Arrays.asList("Пока", "Спасибо", "Пожалуйста"),
                        1 // индекс "Спасибо"
                )
        );

        Lesson lesson1 = new Lesson(1,
                Language.ENGLISH,
                "Basic greetings",
                lesson1Exercises);
        lessons.add(lesson1);

        // Lesson 2: Simple present
        List<Exercise> lesson2Exercises = new ArrayList<>();
        lesson2Exercises.add(
                factory.createFillGap("I ___ a student.", "am")
        );
        lesson2Exercises.add(
                factory.createFillGap("She ___ from Germany.", "is")
        );
        lesson2Exercises.add(
                factory.createMultipleChoice(
                        "Выбери правильный вариант: He ___ football.",
                        Arrays.asList("play", "plays", "playing"),
                        1
                )
        );

        Lesson lesson2 = new Lesson(2,
                Language.ENGLISH,
                "Simple Present Tense",
                lesson2Exercises);
        lessons.add(lesson2);

        return lessons;
    }
}
