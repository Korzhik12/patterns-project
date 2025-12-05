package models;

import java.util.List;
import patterns.factory.Exercise;

public class Lesson {
    private final int id;
    private final Language language;
    private final String title;
    private final List<Exercise> exercises;

    public Lesson(int id, Language language, String title, List<Exercise> exercises) {
        this.id = id;
        this.language = language;
        this.title = title;
        this.exercises = exercises;
    }

    public int getId() {
        return id;
    }

    public Language getLanguage() {
        return language;
    }

    public String getTitle() {
        return title;
    }

    public List<Exercise> getExercises() {
        return exercises;
    }

    @Override
    public String toString() {
        return "Lesson{" +
                "id=" + id +
                ", language=" + language +
                ", title='" + title + '\'' +
                ", exercisesCount=" + (exercises != null ? exercises.size() : 0) +
                '}';
    }
}
