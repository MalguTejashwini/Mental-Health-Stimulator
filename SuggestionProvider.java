import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.*;

public class SuggestionProvider extends MoodChecker {

    private static final Map<String, String[]> staticTips = new HashMap<>();
    private static final Map<String, String> moodActivities = new HashMap<>();

    static {
        staticTips.put("happy", new String[]{
                "Keep up the great mood! Smile and spread positivity.",
                "Try to share your happiness with friends or family.",
                "Keep doing things that make you smile."
        });
        staticTips.put("sad", new String[]{
                "It’s okay to feel sad. Remember, brighter days are ahead.",
                "Try a short walk outside or listen to your favorite music.",
                "Consider talking to someone you trust."
        });
        staticTips.put("stressed", new String[]{
                "Deep breathing helps reduce stress. Try it now!",
                "Take a short break and do something you enjoy.",
                "Meditation or mindfulness can help clear your mind."
        });
        staticTips.put("anxious", new String[]{
                "Focus on your breathing and ground yourself in the present moment.",
                "Write down your thoughts to help clear your mind.",
                "Try gentle exercise like stretching or yoga."
        });
        staticTips.put("angry", new String[]{
                "Take deep breaths and count to ten before reacting.",
                "Engage in physical activity like walking or jogging.",
                "Try to express your feelings calmly."
        });
        staticTips.put("neutral", new String[]{
                "Maintain your balance by doing something you enjoy.",
                "Consider planning an activity that lifts your mood.",
                "Keep your mind active and positive."
        });

        moodActivities.put("happy", "How about sharing a smile or calling a friend?");
        moodActivities.put("sad", "Try journaling your thoughts or a calming breathing exercise.");
        moodActivities.put("stressed", "Consider a short mindfulness meditation or stretching.");
        moodActivities.put("anxious", "Try grounding exercises or gentle yoga.");
        moodActivities.put("angry", "Go for a brisk walk or try progressive muscle relaxation.");
        moodActivities.put("neutral", "Engage in a creative hobby or light exercise.");
    }

    public SuggestionProvider(String mood) {
        super(mood);
    }

    public String getSuggestion() {
        if (mood.equals("sad") || mood.equals("stressed")) {
            String quote = fetchMotivationalQuote();
            if (quote != null) {
                String activity = moodActivities.getOrDefault(mood, "");
                return "Motivational Quote for you:\n\"" + quote + "\"" +
                        (activity.isEmpty() ? "" : "\nActivity Suggestion: " + activity);
            }
        }

        if (staticTips.containsKey(mood)) {
            String[] tips = staticTips.get(mood);
            Random rand = new Random();
            String baseSuggestion = tips[rand.nextInt(tips.length)];
            String activity = moodActivities.getOrDefault(mood, "");
            return baseSuggestion + (activity.isEmpty() ? "" : "\nActivity Suggestion: " + activity);
        }

        return "Stay positive and take care of yourself!";
    }

    private String fetchMotivationalQuote() {
        String apiURL = "https://type.fit/api/quotes";

        try {
            URL url = new URL(apiURL);
            HttpURLConnection con = (HttpURLConnection) url.openConnection();
            con.setRequestMethod("GET");
            con.setConnectTimeout(3000);
            con.setReadTimeout(3000);

            int status = con.getResponseCode();
            if (status != 200) return null;

            BufferedReader in = new BufferedReader(new InputStreamReader(con.getInputStream()));
            StringBuilder jsonContent = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null) {
                jsonContent.append(line);
            }
            in.close();
            con.disconnect();

            String json = jsonContent.toString();

            String[] parts = json.split("\"text\":\"");
            if (parts.length < 2) return null;
            Random rand = new Random();
            int index = rand.nextInt(parts.length - 1) + 1;

            String selectedPart = parts[index];
            int endQuoteIndex = selectedPart.indexOf("\"");
            String quote = selectedPart.substring(0, endQuoteIndex);

            quote = quote.replace("\\n", " ").replace("\\\"", "\"");
            return quote;

        } catch (Exception e) {
            return null;
        }
    }
}
