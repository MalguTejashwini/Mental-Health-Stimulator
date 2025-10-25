import java.util.Scanner;

public class MentalHealthSimulator {

    private User user;
    private HistoryManager historyManager;
    private Scanner scanner;

    public MentalHealthSimulator() {
        scanner = new Scanner(System.in);
    }

    public void run() {
        System.out.println("Welcome to the Mental Health Simulator!");

        user = new User();
        user.login();

        System.out.println("Hello " + user.getUsername() + ", welcome to the Mental Health Simulator!");

        historyManager = new HistoryManager(user.getUsername());

        dailyCheckInReminder();

        boolean exit = false;
        while (!exit) {
            System.out.println("\nPlease select an option:");
            System.out.println("1. Input your current mood");
            System.out.println("2. View mood history");
            System.out.println("3. View mood statistics");
            System.out.println("4. Exit");

            System.out.print("Enter choice (1-4): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    inputMood();
                    break;
                case "2":
                    historyManager.printHistory();
                    break;
                case "3":
                    historyManager.printMoodStatistics();
                    break;
                case "4":
                    exit = true;
                    System.out.println("Goodbye! Take care of your mental health.");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter a number from 1 to 4.");
            }
        }
    }

    private void dailyCheckInReminder() {
        System.out.println("\n=== Daily Check-In ===");
        System.out.println("Remember to check your mood daily for better mental health.");
    }

    private void inputMood() {
        System.out.print("Enter your current mood (happy, sad, stressed, anxious, angry, neutral): ");
        String moodInput = scanner.nextLine().trim().toLowerCase();

        boolean valid = isValidMood(moodInput);

        if (!valid) {
            System.out.println("Mood not recognized. Please enter one of the listed moods.");
            return;
        }

        SuggestionProvider suggestionProvider = new SuggestionProvider(moodInput);
        String suggestion = suggestionProvider.getSuggestion();

        System.out.println("\nSuggestion/Quote:");
        System.out.println(suggestion);

        String reflectionNote = "";
        System.out.print("Would you like to add a reflection note? (yes/no): ");
        String answer = scanner.nextLine().trim().toLowerCase();
        if (answer.equals("yes")) {
            System.out.println("Enter your reflection note:");
            reflectionNote = scanner.nextLine();
        }

        historyManager.addEntry(moodInput, suggestion, reflectionNote);
    }

    private boolean isValidMood(String mood) {
        return mood.equals("happy") || mood.equals("sad") || mood.equals("stressed") ||
                mood.equals("anxious") || mood.equals("angry") || mood.equals("neutral");
    }

    public static void main(String[] args) {
        MentalHealthSimulator simulator = new MentalHealthSimulator();
        simulator.run();
    }
}
