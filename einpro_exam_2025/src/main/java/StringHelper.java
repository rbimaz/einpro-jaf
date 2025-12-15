public class StringHelper {

    public static int countWords(String input) {
        // Prüfung auf null
        if (input == null) {
            return 0;
        }

        // Führende und nachfolgende Leerzeichen entfernen
        String trimmed = input.trim();

        // Prüfung auf leeren String nach trim
        if (trimmed.length() == 0) {
            return 0;
        }

        // Wörter zählen mit split
        // split("\\s+") trennt bei einem oder mehreren Leerzeichen
        String[] words = trimmed.split("\\s+");

        return words.length;
    }
}