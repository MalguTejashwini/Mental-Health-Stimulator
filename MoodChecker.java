public abstract class MoodChecker {
    protected String mood;

    public MoodChecker(String mood) {
        this.mood = mood.toLowerCase();
    }

    public abstract String getSuggestion();
}
