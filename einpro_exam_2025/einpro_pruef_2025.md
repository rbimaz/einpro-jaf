# Aufgabe 1 – Array-Summe

Erstellen Sie die Methode `calculateArraySum` in der Klasse `ArrayHelper`.

```java
public class ArrayHelper {

    public static int calculateSum(int[] inputArray) {
        //Ihre Implementierung hier
    }
}
```

### Verhalten:
- Wenn das übergebene Array `inputArray` den Wert `null` hat, soll die Methode `0` zurückgeben.
- Wenn das Array leer ist, soll ebenfalls `0` zurückgegeben werden.
- In allen anderen Fällen soll die Summe aller Ganzzahlen im Array berechnet werden.

### Beispiele:
```java
calculateSum(new int[] {})          // → 0
calculateSum(null)                  // → 0
calculateSum(new int[] {2, 3, -1})  // → 4
```

---

# Aufgabe 2 – Vokale zählen

Implementieren Sie die Methode `countVowels` in der Klasse `TextAnalyser`.

```java
public class TextAnalyser {

    public int countVowels(String input) {
        //Ihre Implementierung hier
    }
}
```

### Verhalten:
- Wenn der übergebene String `null` oder leer ist, soll `0` zurückgegeben werden.
- Ansonsten wird die Anzahl der Vokale (`a, e, i, o, u`) gezählt, unabhängig von Groß-/Kleinschreibung.

---

# Aufgabe 3 – Gerade Zahlen filtern

Erstellen Sie die Methode `filterEvenNumbers` in der Klasse `ListHelper`.

```java
import java.util.ArrayList;

public class ListHelper {
    
    public ArrayList<Integer> filterEvenNumbers(ArrayList<Integer> numbers) {
        // Ihre Implementierung hier
    }
}
```

### Verhalten:
- Wenn `numbers == null` oder leer ist, wird eine leere Liste zurückgegeben.
- Sonst wird eine neue Liste mit nur den geraden Zahlen (inklusive negativer und 0) erzeugt.

### Beispiele:
```java
filterEvenNumbers(new ArrayList<>())                          // → []
filterEvenNumbers(null)                                       // → []
filterEvenNumbers(new ArrayList<>(List.of(1, 3, 5)))          // → []
filterEvenNumbers(new ArrayList<>(List.of(-2, 0, 2, 7, 10)))  // → [-2, 0, 2, 10]
```

---

# Aufgabe 4 – Wörter zählen

Erstellen Sie die Methode `countWords` in der Klasse `StringHelper`.

```java
public class StringHelper {
    
    public int countWords(String input) {
        // Ihre Implementierung hier
    }
}
```

### Verhalten:
- Wenn der übergebene String `null`, leer oder nur Leerzeichen enthält, soll `0` zurückgegeben werden.
- Sonst wird die Anzahl der Wörter gezählt (Wörter sind durch Leerzeichen getrennt).

### Beispiele:
```java
countWords("")            // → 0
countWords(null)          // → 0
countWords("   ")         // → 0
countWords("Hallo")       // → 1
countWords("Hallo Welt")  // → 2
```

---

# Aufgabe 5 – Abhebungen prüfen

Gegeben ist die Klasse `BankAccount`. Erstellen Sie die Methode `withdraw`.

```java
public class BankAccount {
    
    private double balance;
    private static final double MAX_WITHDRAWAL = 1000.0;
    
    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public void withdraw(double amount) throws IllegalArgumentException, IllegalStateException {
        // Ihre Implementierung hier
    }
}
```

### Verhalten:
1. **IllegalArgumentException**, wenn
    - `amount` negativ ist
    - `amount` größer als `MAX_WITHDRAWAL` ist

2. **IllegalStateException**, wenn
    - `balance` kleiner als `amount` ist

3. Nur wenn alle Prüfungen bestanden sind, wird `balance` reduziert.

---

# Aufgabe 6 – Passwortvalidierung

Erstellen Sie die Methode `validate` in der Klasse `PasswordValidator`, die ein übergebenes Passwort überprüft.

```java
public class PasswordValidator {

    public static boolean validate(String password) {
        // Ihre Implementierung hier
    }
}
```

### Verhalten:

1. **Null-Prüfung:**
    - Wenn `password` `null` ist → `IllegalArgumentException("Password ist null")`

2. **Längenprüfung:**
    - Wenn `password.length() < 8` → `SecurityException("Password hat nicht die erforderliche Länge")`

3. **Zeichenanforderungen:**
    - Mindestens **ein Großbuchstabe (A–Z)**
    - Mindestens **eine Ziffer (0–9)**
    - Mindestens **ein Sonderzeichen** aus `!?#$`
    - Sonst → `SecurityException("Password hat nicht die erforderlichen Zeichen")`

4. **Erfolgsfall:**
    - Gibt `true` zurück, wenn alles erfüllt ist.

---

### Hinweise:
- Verwenden Sie:
    - `Character.isUpperCase(c)`
    - `Character.isDigit(c)`
    - `"!?#$".indexOf(c)`
- Reihenfolge der Prüfungen: **null → Länge → Zeichenanforderungen**
