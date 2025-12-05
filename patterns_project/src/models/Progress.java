package models;

public class Progress {
    private int totalExercises;
    private int correctAnswers;

    public void registerAnswer(boolean isCorrect) {
        totalExercises++;
        if (isCorrect) {
            correctAnswers++;
        }
    }

    public int getTotalExercises() {
        return totalExercises;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public double getSuccessRate() {
        if (totalExercises == 0) {
            return 0.0;
        }
        return (correctAnswers * 100.0) / totalExercises;
    }

    @Override
    public String toString() {
        return "Progress{" +
                "totalExercises=" + totalExercises +
                ", correctAnswers=" + correctAnswers +
                ", successRate=" + getSuccessRate() + "%" +
                '}';
    }
}
