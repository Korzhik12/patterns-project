package patterns.factory;

public interface Exercise {
    String getQuestionText();
    String getCorrectAnswer();
    ExerciseType getType();

    // Для Multiple Choice можно вернуть варианты,
    // для остальных типов можно возвращать null или пустой массив.
    default String[] getOptions() {
        return null;
    }
}
