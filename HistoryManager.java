import java.io.*;
import java.text.SimpleDateFormat;
import java.util.*;

public class HistoryManager {
    private final List<MoodEntry> history;
    private final String username;
    private final String historyFile;

    public static class MoodEntry implements Serializable {
        private final String mood;
        private final String suggestion;
        private final Date timestamp;
        private final String reflectionNote;

        public MoodEntry(String mood, String suggestion, Date timestamp, String reflectionNote) {
            this.mood = mood;
            this.suggestion = suggestion;
            this.timestamp = timestamp;
            this.reflectionNote = reflectionNote;
        }

        public String getMood() {
            return mood;
        }

        public String getSuggestion() {
            return suggestion;
        }

        public Date getTimestamp() {
            return timestamp;
        }

        public String getReflectionNote() {
            return reflectionNote;
        }
    }

    public HistoryManager(String username) {
        this.username = username;
        this.history = new ArrayList<>();
        this.historyFile = username + "_mood_history.dat";
        loadHistoryFromFile();
    }

    public void addEntry(String mood, String suggestion, String reflectionNote) {
        MoodEntry entry = new MoodEntry(mood, suggestion, new Date(), reflectionNote);
        history.add(entry);
        saveHistoryToFile();
    }

    public List<MoodEntry> getHistory() {
        return history;
    }

    private void saveHistoryToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(historyFile))) {
            oos.writeObject(history);
        } catch (IOException e) {
            System.out.println("Error saving history: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private void loadHistoryFromFile() {
        File file = new File(historyFile);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                List<MoodEntry> loadedHistory = (List<MoodEntry>) ois.readObject();
                history.addAll(loadedHistory);
            } catch (Exception e) {
                System.out.println("Could not load history file, starting fresh.");
            }
        }
    }

    public void printHistory() {
        if (history.isEmpty()) {
            System.out.println("No mood history available.");
            return;
        }
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-yyyy HH:mm:ss");
        System.out.println("\n--- Mood History ---");
        for (MoodEntry entry : history) {
            System.out.println("Date: " + sdf.format(entry.getTimestamp()));
            System.out.println("Mood: " + entry.getMood());
            System.out.println("Suggestion: " + entry.getSuggestion());
            if (entry.getReflectionNote() != null && !entry.getReflectionNote().isEmpty()) {
                System.out.println("Reflection Note: " + entry.getReflectionNote());
            }
            System.out.println("-----------------------");
        }
    }

    public void printMoodStatistics() {
        if (history.isEmpty()) {
            System.out.println("No mood history available for statistics.");
            return;
        }
        Map<String, Integer> freq = new HashMap<>();
        for (MoodEntry e : history) {
            freq.put(e.getMood(), freq.getOrDefault(e.getMood(), 0) + 1);
        }

        System.out.println("\n--- Mood Frequency Statistics ---");
        freq.forEach((mood, count) -> System.out.println(mood + ": " + count));

        System.out.println("\n--- Last 10 moods ---");
        int start = Math.max(history.size() - 10, 0);
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM HH:mm");
        for (int i = start; i < history.size(); i++) {
            MoodEntry e = history.get(i);
            System.out.println(e.getMood() + " at " + sdf.format(e.getTimestamp()));
        }
    }
}
