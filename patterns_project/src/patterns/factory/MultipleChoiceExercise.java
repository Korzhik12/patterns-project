package patterns.factory;

import java.util.Arrays;

public class MultipleChoiceExercise implements Exercise {

    private final String question;
    private final String[] options;
    private final int correctOptionIndex; // индекс правильного ответа в массиве options

    public MultipleChoiceExercise(String question, String[] options, int correctOptionIndex) {
        this.question = question;
        this.options = options;
        this.correctOptionIndex = correctOptionIndex;
    }

    @Override
    public String getQuestionText() {
        StringBuilder sb = new StringBuilder(question).append("\n");
        for (int i = 0; i < options.length; i++) {
            sb.append(i + 1).append(") ").append(options[i]).append("\n");
        }
        return sb.toString();
    }

    @Override
    public String getCorrectAnswer() {
        return options[correctOptionIndex];
    }

    @Override
    public ExerciseType getType() {
        return ExerciseType.MULTIPLE_CHOICE;
    }

    @Override
    public String[] getOptions() {
        return options;
    }

    @Override
    public String toString() {
        return "MultipleChoiceExercise{" +
                "question='" + question + '\'' +
                ", options=" + Arrays.toString(options) +
                ", correctOptionIndex=" + correctOptionIndex +
                '}';
    }
}
