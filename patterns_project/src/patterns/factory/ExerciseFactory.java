package patterns.factory;

import java.util.List;

public abstract class ExerciseFactory {

    public abstract Exercise createMultipleChoice(String question,
                                                  List<String> options,
                                                  int correctIndex);

    public abstract Exercise createTranslate(String phrase,
                                             String correctTranslation);

    public abstract Exercise createFillGap(String sentenceWithGap,
                                           String correctWord);
}
