package models;

public class User {
    private final int id;
    private String name;
    private Language selectedLanguage;
    private Progress progress;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
        this.progress = new Progress();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Language getSelectedLanguage() {
        return selectedLanguage;
    }

    public void setSelectedLanguage(Language selectedLanguage) {
        this.selectedLanguage = selectedLanguage;
    }

    public Progress getProgress() {
        return progress;
    }

    public void setProgress(Progress progress) {
        this.progress = progress;
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", selectedLanguage=" + selectedLanguage +
                ", progress=" + progress +
                '}';
    }
}
