package patterns.factory;

public class TranslateExercise implements Exercise {

    private final String phrase;          // например: "Hello"
    private final String correctTranslation; // например: "Привет"

    public TranslateExercise(String phrase, String correctTranslation) {
        this.phrase = phrase;
        this.correctTranslation = correctTranslation;
    }

    @Override
    public String getQuestionText() {
        return "Переведи фразу: \"" + phrase + "\"";
    }

    @Override
    public String getCorrectAnswer() {
        return correctTranslation;
    }

    @Override
    public ExerciseType getType() {
        return ExerciseType.TRANSLATE;
    }

    @Override
    public String toString() {
        return "TranslateExercise{" +
                "phrase='" + phrase + '\'' +
                ", correctTranslation='" + correctTranslation + '\'' +
                '}';
    }
}
