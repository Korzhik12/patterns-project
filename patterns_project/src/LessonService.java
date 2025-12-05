package services;

import data.SampleLessons;
import models.Language;
import models.Lesson;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class LessonService {

    private final List<Lesson> allLessons = new ArrayList<>();

    public LessonService() {
        // Здесь можно загружать уроки для разных языков
        allLessons.addAll(SampleLessons.createEnglishA1Lessons());
        // TODO: добавить уроки для других языков (German, Korean и т.д.)
    }

    public List<Lesson> getLessonsByLanguage(Language language) {
        return allLessons.stream()
                .filter(lesson -> lesson.getLanguage() == language)
                .collect(Collectors.toList());
    }

    public Lesson getLessonById(int id) {
        return allLessons.stream()
                .filter(lesson -> lesson.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public List<Lesson> getAllLessons() {
        return new ArrayList<>(allLessons);
    }
}
