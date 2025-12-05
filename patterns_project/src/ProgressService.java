package services;

import models.Progress;
import models.User;

public class ProgressService {

    public void registerAnswer(User user, boolean isCorrect) {
        if (user == null) return;
        Progress progress = user.getProgress();
        if (progress == null) {
            progress = new Progress();
            user.setProgress(progress);
        }
        progress.registerAnswer(isCorrect);
    }

    public Progress getProgress(User user) {
        if (user == null) return null;
        return user.getProgress();
    }

    public void resetProgress(User user) {
        if (user == null) return;
        user.setProgress(new Progress());
    }
}
