
public class NumberAnalyzer {

    public static Integer findMaximum(java.util.ArrayList<Integer> numbers) {
        // Prüfung auf null
        if (numbers == null) {
            return null;
        }
        // Prüfung auf leere Liste
        if (numbers.size() == 0) {
            return null;
        }
        // Maximum mit erstem Element initialisieren
        int max = numbers.get(0);

        // Durch alle restlichen Elemente iterieren
        for (int i = 1; i < numbers.size(); i++) {
            if (numbers.get(i) > max) {
                max = numbers.get(i);
            }
        }

        return max;
    }
}
