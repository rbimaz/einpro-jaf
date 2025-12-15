public class ArrayHelper {

    public static int calculateSum(int[] inputArray) {
        // Prüfung auf null
        if (inputArray == null) {
            return 0;
        }

        // Prüfung auf leeres Array
        if (inputArray.length == 0) {
            return 0;
        }

        // Summe berechnen
        int sum = 0;
        for (int number : inputArray) {
            sum += number;
        }

        return sum;
    }
}