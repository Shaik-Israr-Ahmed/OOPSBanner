
public class OOPSBannerAppUC7 {

    static class CharacterPatternMap {

        private char character;
        private String[] pattern;

    
        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

       
        public char getCharacter() {
            return character;
        }

       
        public String[] getPattern() {
            return pattern;
        }
    }

   
    public static CharacterPatternMap getOPattern() {

        String[] pattern = {
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        };

        return new CharacterPatternMap('O', pattern);
    }

    
    public static CharacterPatternMap getPPattern() {

        String[] pattern = {
                "**** ",
                "*   *",
                "*   *",
                "**** ",
                "*    ",
                "*    ",
                "*    "
        };

        return new CharacterPatternMap('P', pattern);
    }

    public static CharacterPatternMap getSPattern() {

        String[] pattern = {
                " ****",
                "*    ",
                "*    ",
                " *** ",
                "    *",
                "    *",
                "**** "
        };

        return new CharacterPatternMap('S', pattern);
    }

    public static void main(String[] args) {

        CharacterPatternMap[] letters = {
                getOPattern(),
                getOPattern(),
                getPPattern(),
                getSPattern()
        };

        StringBuilder bannerLine;

        for (int i = 0; i < 7; i++) {

            bannerLine = new StringBuilder();

            for (CharacterPatternMap letter : letters) {
                bannerLine.append(letter.getPattern()[i]).append("   ");
            }

            System.out.println(bannerLine);
        }
    }
}
