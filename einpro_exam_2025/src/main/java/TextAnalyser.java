public class TextAnalyser {

    public static int countVowels(String input) {
        // Prüfung auf null
        if (input == null) {
            return 0;
        }
        // Prüfung auf leeren String
        if (input.length() == 0) {
            return 0;
        }
        // Vokale zählen
        int count = 0;
        String vowels = "aeiouAEIOU";

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (vowels.indexOf(c) != -1) {
                count++;
            }
        }
        return count;
    }
}
