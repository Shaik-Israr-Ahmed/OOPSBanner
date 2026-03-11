import java.util.HashMap;
import java.util.Map;

public class OOPSBannerAppUC8 {

    
    public static Map<Character, String[]> getCharacterPatterns() {

        Map<Character, String[]> patternMap = new HashMap<>();

        patternMap.put('O', new String[]{
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        });

        patternMap.put('P', new String[]{
                "**** ",
                "*   *",
                "*   *",
                "**** ",
                "*    ",
                "*    ",
                "*    "
        });

        patternMap.put('S', new String[]{
                " ****",
                "*    ",
                "*    ",
                " *** ",
                "    *",
                "    *",
                "**** "
        });

        return patternMap;
    }

   
    public static void displayBanner(String message, Map<Character, String[]> patterns) {

        StringBuilder lineBuilder;

        for (int i = 0; i < 7; i++) {

            lineBuilder = new StringBuilder();

            for (char ch : message.toCharArray()) {

                String[] pattern = patterns.get(ch);

                if (pattern != null) {
                    lineBuilder.append(pattern[i]).append("   ");
                }
            }

            System.out.println(lineBuilder);
        }
    }

   
    public static void main(String[] args) {

        Map<Character, String[]> characterPatterns = getCharacterPatterns();

        String message = "OOPS";

        displayBanner(message, characterPatterns);
    }
}