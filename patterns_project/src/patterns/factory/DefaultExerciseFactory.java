package patterns.factory;

import java.util.List;

public class DefaultExerciseFactory extends ExerciseFactory {

    @Override
    public Exercise createMultipleChoice(String question,
                                         List<String> options,
                                         int correctIndex) {
        String[] opts = options.toArray(new String[0]);
        return new MultipleChoiceExercise(question, opts, correctIndex);
    }

    @Override
    public Exercise createTranslate(String phrase,
                                    String correctTranslation) {
        return new TranslateExercise(phrase, correctTranslation);
    }

    @Override
    public Exercise createFillGap(String sentenceWithGap,
                                  String correctWord) {
        return new FillGapExercise(sentenceWithGap, correctWord);
    }
}
