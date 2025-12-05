package patterns.factory;

public class FillGapExercise implements Exercise {

    private final String sentenceWithGap;   // например: "I ___ a student."
    private final String correctWord;       // "am"

    public FillGapExercise(String sentenceWithGap, String correctWord) {
        this.sentenceWithGap = sentenceWithGap;
        this.correctWord = correctWord;
    }

    @Override
    public String getQuestionText() {
        return "Заполни пропуск: " + sentenceWithGap;
    }

    @Override
    public String getCorrectAnswer() {
        return correctWord;
    }

    @Override
    public ExerciseType getType() {
        return ExerciseType.FILL_GAP;
    }

    @Override
    public String toString() {
        return "FillGapExercise{" +
                "sentenceWithGap='" + sentenceWithGap + '\'' +
                ", correctWord='" + correctWord + '\'' +
                '}';
    }
}
