import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;


import testing.UniGraderTestResultExtension;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@ExtendWith(UniGraderTestResultExtension.class)
public class ExamUnitTest {



        private static Class<?> arrayHelperClass;
        private static Class<?> textAnalyserClass;
        private static Class<?> NumberAnalyser;
        private static Class<?> stringHelperClass;
        private static Class<?> bankAccountClass;
        private static Class<?> passwordValidatorClass;

        @BeforeAll
        static void setUp() {
            try {
                arrayHelperClass = Class.forName("ArrayHelper");
                textAnalyserClass = Class.forName("TextAnalyser");
                NumberAnalyser = Class.forName("NumberAnalyzer");
                stringHelperClass = Class.forName("StringHelper");
                bankAccountClass = Class.forName("BankAccount");
                passwordValidatorClass = Class.forName("PasswordValidator");
            } catch (ClassNotFoundException e) {
                System.out.println("Eine oder mehrere Klassen wurden nicht gefunden: " + e.getMessage());
            }
        }

        // ========== AUFGABE 1: ArrayHelper ==========

        /*@Test
        @Order(1)
        @DisplayName("Aufgabe 1: Klasse ArrayHelper existiert")
        void testArrayHelperClassExists() {
            assertNotNull(arrayHelperClass, "Klasse ArrayHelper nicht gefunden.");
        }*/

        @Test
        @Order(2)
        @DisplayName("Aufgabe 1: Methode calculateSum existiert")
        void testCalculateSumMethodExists() {
            try {
                Method method = arrayHelperClass.getDeclaredMethod("calculateSum", int[].class);
                assertEquals(int.class, method.getReturnType(), "Rückgabetyp von calculateSum muss int sein.");
                assertTrue(Modifier.isStatic(method.getModifiers()), "Methode calculateSum muss static sein.");
                assertTrue(Modifier.isPublic(method.getModifiers()), "Methode calculateSum muss public sein.");
            } catch (NoSuchMethodException e) {
                fail("Methode calculateSum(int[]) nicht gefunden.");
            }
        }

        @Test
        @Order(3)
        @DisplayName("Aufgabe 1: calculateSum mit null-Array")
        void testCalculateSumWithNull() {
            try {
                Method method = arrayHelperClass.getDeclaredMethod("calculateSum", int[].class);
                Object result = method.invoke(null, (Object) null);
                assertEquals(0, result, "Bei null-Array sollte 0 zurückgegeben werden.");
            } catch (Exception e) {
                fail("Fehler beim Aufruf von calculateSum mit null: " + e.getMessage());
            }
        }

        @Test
        @Order(4)
        @DisplayName("Aufgabe 1: calculateSum mit leerem Array")
        void testCalculateSumWithEmptyArray() {
            try {
                Method method = arrayHelperClass.getDeclaredMethod("calculateSum", int[].class);
                Object result = method.invoke(null, new int[]{});
                assertEquals(0, result, "Bei leerem Array sollte 0 zurückgegeben werden.");
            } catch (Exception e) {
                fail("Fehler beim Aufruf von calculateSum mit leerem Array: " + e.getMessage());
            }
        }

        @Test
        @Order(5)
        @DisplayName("Aufgabe 1: calculateSum mit positiven Zahlen")
        void testCalculateSumWithPositiveNumbers() {
            try {
                Method method = arrayHelperClass.getDeclaredMethod("calculateSum", int[].class);
                Object result = method.invoke(null, new int[]{1, 2, 3, 4});
                assertEquals(10, result, "Summe von {1, 2, 3, 4} sollte 10 sein.");
            } catch (Exception e) {
                fail("Fehler beim Aufruf von calculateSum: " + e.getMessage());
            }
        }

        @Test
        @Order(6)
        @DisplayName("Aufgabe 1: calculateSum mit gemischten Zahlen")
        void testCalculateSumWithMixedNumbers() {
            try {
                Method method = arrayHelperClass.getDeclaredMethod("calculateSum", int[].class);
                Object result = method.invoke(null, new int[]{2, 3, -1});
                assertEquals(4, result, "Summe von {2, 3, -1} sollte 4 sein.");
            } catch (Exception e) {
                fail("Fehler beim Aufruf von calculateSum: " + e.getMessage());
            }
        }

        @Test
        @Order(7)
        @DisplayName("Aufgabe 1: calculateSum mit negativen Zahlen")
        void testCalculateSumWithNegativeNumbers() {
            try {
                Method method = arrayHelperClass.getDeclaredMethod("calculateSum", int[].class);
                Object result = method.invoke(null, new int[]{-5, -10, -3});
                assertEquals(-18, result, "Summe von {-5, -10, -3} sollte -18 sein.");
            } catch (Exception e) {
                fail("Fehler beim Aufruf von calculateSum: " + e.getMessage());
            }
        }

        // ========== AUFGABE 2: TextAnalyser ==========

        /*@Test
        @Order(8)
        @DisplayName("Aufgabe 2: Klasse TextAnalyser existiert")
        void testTextAnalyserClassExists() {
            assertNotNull(textAnalyserClass, "Klasse TextAnalyser nicht gefunden.");
        }*/

        @Test
        @Order(9)
        @DisplayName("Aufgabe 2: Methode countVowels existiert")
        void testCountVowelsMethodExists() {
            try {
                Method method = textAnalyserClass.getDeclaredMethod("countVowels", String.class);
                assertEquals(int.class, method.getReturnType(), "Rückgabetyp von countVowels muss int sein.");
                assertTrue(Modifier.isStatic(method.getModifiers()), "Methode countVowels muss static sein.");
                assertTrue(Modifier.isPublic(method.getModifiers()), "Methode countVowels muss public sein.");
            } catch (NoSuchMethodException e) {
                fail("Methode countVowels(String) nicht gefunden.");
            }
        }

        @Test
        @Order(10)
        @DisplayName("Aufgabe 2: countVowels mit null")
        void testCountVowelsWithNull() {
            try {
                Method method = textAnalyserClass.getDeclaredMethod("countVowels", String.class);
                Object result = method.invoke(null, (Object) null);
                assertEquals(0, result, "Bei null sollte 0 zurückgegeben werden.");
            } catch (Exception e) {
                fail("Fehler beim Aufruf von countVowels mit null: " + e.getMessage());
            }
        }

        @Test
        @Order(11)
        @DisplayName("Aufgabe 2: countVowels mit leerem String")
        void testCountVowelsWithEmptyString() {
            try {
                Method method = textAnalyserClass.getDeclaredMethod("countVowels", String.class);
                Object result = method.invoke(null, "");
                assertEquals(0, result, "Bei leerem String sollte 0 zurückgegeben werden.");
            } catch (Exception e) {
                fail("Fehler beim Aufruf von countVowels mit leerem String: " + e.getMessage());
            }
        }

        @Test
        @Order(12)
        @DisplayName("Aufgabe 2: countVowels mit nur Konsonanten")
        void testCountVowelsWithOnlyConsonants() {
            try {
                Method method = textAnalyserClass.getDeclaredMethod("countVowels", String.class);
                Object result = method.invoke(null, "bcdfg");
                assertEquals(0, result, "Bei 'bcdfg' sollte 0 zurückgegeben werden.");
            } catch (Exception e) {
                fail("Fehler beim Aufruf von countVowels: " + e.getMessage());
            }
        }

        @Test
        @Order(13)
        @DisplayName("Aufgabe 2: countVowels mit Kleinbuchstaben")
        void testCountVowelsWithLowercase() {
            try {
                Method method = textAnalyserClass.getDeclaredMethod("countVowels", String.class);
                Object result = method.invoke(null, "hello");
                assertEquals(2, result, "Bei 'hello' sollten 2 Vokale gezählt werden.");
            } catch (Exception e) {
                fail("Fehler beim Aufruf von countVowels: " + e.getMessage());
            }
        }

        @Test
        @Order(14)
        @DisplayName("Aufgabe 2: countVowels mit Groß- und Kleinbuchstaben")
        void testCountVowelsWithMixedCase() {
            try {
                Method method = textAnalyserClass.getDeclaredMethod("countVowels", String.class);
                Object result = method.invoke(null, "AEIOUaeiou");
                assertEquals(10, result, "Bei 'AEIOUaeiou' sollten 10 Vokale gezählt werden.");
            } catch (Exception e) {
                fail("Fehler beim Aufruf von countVowels: " + e.getMessage());
            }
        }

        @Test
        @Order(15)
        @DisplayName("Aufgabe 2: countVowels mit gemischtem Text")
        void testCountVowelsWithMixedText() {
            try {
                Method method = textAnalyserClass.getDeclaredMethod("countVowels", String.class);
                Object result = method.invoke(null, "Programming");
                assertEquals(3, result, "Bei 'Programming' sollten 3 Vokale gezählt werden.");
            } catch (Exception e) {
                fail("Fehler beim Aufruf von countVowels: " + e.getMessage());
            }
        }

        // ========== AUFGABE 3: NumberAnalyzer ==========

        /*@Test
        @Order(16)
        @DisplayName("Aufgabe 3: Klasse NumberAnalyzer existiert")
        void testNumberAnalyzerClassExists() {
            try {
                Class<?> numberAnalyzerClass = Class.forName("NumberAnalyzer");
                assertNotNull(numberAnalyzerClass, "Klasse NumberAnalyzer nicht gefunden.");
            } catch (ClassNotFoundException e) {
                fail("Klasse NumberAnalyzer nicht gefunden.");
            }
        }*/

        @Test
        @Order(17)
        @DisplayName("Aufgabe 3: Methode findMaximum existiert")
        void testFindMaximumMethodExists() {
            try {
                Class<?> numberAnalyzerClass = Class.forName("NumberAnalyzer");
                Method method = numberAnalyzerClass.getDeclaredMethod("findMaximum", ArrayList.class);
                assertEquals(Integer.class, method.getReturnType(), "Rückgabetyp von findMaximum muss Integer sein.");
                assertTrue(Modifier.isStatic(method.getModifiers()), "Methode findMaximum muss static sein.");
                assertTrue(Modifier.isPublic(method.getModifiers()), "Methode findMaximum muss public sein.");
            } catch (ClassNotFoundException e) {
                fail("Klasse NumberAnalyzer nicht gefunden.");
            } catch (NoSuchMethodException e) {
                fail("Methode findMaximum(ArrayList) nicht gefunden.");
            }
        }

        @Test
        @Order(18)
        @DisplayName("Aufgabe 3: findMaximum mit null")
        void testFindMaximumWithNull() {
            try {
                Class<?> numberAnalyzerClass = Class.forName("NumberAnalyzer");
                Method method = numberAnalyzerClass.getDeclaredMethod("findMaximum", ArrayList.class);
                Object result = method.invoke(null, (Object) null);
                assertNull(result, "Bei null sollte null zurückgegeben werden.");
            } catch (Exception e) {
                fail("Fehler beim Aufruf von findMaximum mit null: " + e.getMessage());
            }
        }

        @Test
        @Order(19)
        @DisplayName("Aufgabe 3: findMaximum mit leerer Liste")
        void testFindMaximumWithEmptyList() {
            try {
                Class<?> numberAnalyzerClass = Class.forName("NumberAnalyzer");
                Method method = numberAnalyzerClass.getDeclaredMethod("findMaximum", ArrayList.class);
                Object result = method.invoke(null, new ArrayList<Integer>());
                assertNull(result, "Bei leerer Liste sollte null zurückgegeben werden.");
            } catch (Exception e) {
                fail("Fehler beim Aufruf von findMaximum mit leerer Liste: " + e.getMessage());
            }
        }

        @Test
        @Order(20)
        @DisplayName("Aufgabe 3: findMaximum mit positiven Zahlen")
        void testFindMaximumWithPositiveNumbers() {
            try {
                Class<?> numberAnalyzerClass = Class.forName("NumberAnalyzer");
                Method method = numberAnalyzerClass.getDeclaredMethod("findMaximum", ArrayList.class);
                ArrayList<Integer> input = new ArrayList<>(Arrays.asList(1, 2, 3));
                Object result = method.invoke(null, input);
                assertEquals(3, result, "Maximum von {1, 2, 3} sollte 3 sein.");
            } catch (Exception e) {
                fail("Fehler beim Aufruf von findMaximum: " + e.getMessage());
            }
        }

        @Test
        @Order(21)
        @DisplayName("Aufgabe 3: findMaximum mit negativen Zahlen")
        void testFindMaximumWithNegativeNumbers() {
            try {
                Class<?> numberAnalyzerClass = Class.forName("NumberAnalyzer");
                Method method = numberAnalyzerClass.getDeclaredMethod("findMaximum", ArrayList.class);
                ArrayList<Integer> input = new ArrayList<>(Arrays.asList(-5, -2, -10));
                Object result = method.invoke(null, input);
                assertEquals(-2, result, "Maximum von {-5, -2, -10} sollte -2 sein.");
            } catch (Exception e) {
                fail("Fehler beim Aufruf von findMaximum: " + e.getMessage());
            }
        }

        @Test
        @Order(22)
        @DisplayName("Aufgabe 3: findMaximum mit einem Element")
        void testFindMaximumWithSingleElement() {
            try {
                Class<?> numberAnalyzerClass = Class.forName("NumberAnalyzer");
                Method method = numberAnalyzerClass.getDeclaredMethod("findMaximum", ArrayList.class);
                ArrayList<Integer> input = new ArrayList<>(Arrays.asList(5));
                Object result = method.invoke(null, input);
                assertEquals(5, result, "Maximum von {5} sollte 5 sein.");
            } catch (Exception e) {
                fail("Fehler beim Aufruf von findMaximum: " + e.getMessage());
            }
        }

        // ========== AUFGABE 4: StringHelper ==========

        /*@Test
        @Order(23)
        @DisplayName("Aufgabe 4: Klasse StringHelper existiert")
        void testStringHelperClassExists() {
            assertNotNull(stringHelperClass, "Klasse StringHelper nicht gefunden.");
        }*/

        @Test
        @Order(24)
        @DisplayName("Aufgabe 4: Methode countWords existiert")
        void testCountWordsMethodExists() {
            try {
                Method method = stringHelperClass.getDeclaredMethod("countWords", String.class);
                assertEquals(int.class, method.getReturnType(), "Rückgabetyp von countWords muss int sein.");
                assertTrue(Modifier.isStatic(method.getModifiers()), "Methode countWords muss static sein.");
                assertTrue(Modifier.isPublic(method.getModifiers()), "Methode countWords muss public sein.");
            } catch (NoSuchMethodException e) {
                fail("Methode countWords(String) nicht gefunden.");
            }
        }

        @Test
        @Order(25)
        @DisplayName("Aufgabe 4: countWords mit null")
        void testCountWordsWithNull() {
            try {
                Method method = stringHelperClass.getDeclaredMethod("countWords", String.class);
                Object result = method.invoke(null, (Object) null);
                assertEquals(0, result, "Bei null sollte 0 zurückgegeben werden.");
            } catch (Exception e) {
                fail("Fehler beim Aufruf von countWords mit null: " + e.getMessage());
            }
        }

        @Test
        @Order(26)
        @DisplayName("Aufgabe 4: countWords mit leerem String")
        void testCountWordsWithEmptyString() {
            try {
                Method method = stringHelperClass.getDeclaredMethod("countWords", String.class);
                Object result = method.invoke(null, "");
                assertEquals(0, result, "Bei leerem String sollte 0 zurückgegeben werden.");
            } catch (Exception e) {
                fail("Fehler beim Aufruf von countWords mit leerem String: " + e.getMessage());
            }
        }

        @Test
        @Order(27)
        @DisplayName("Aufgabe 4: countWords mit nur Leerzeichen")
        void testCountWordsWithOnlySpaces() {
            try {
                Method method = stringHelperClass.getDeclaredMethod("countWords", String.class);
                Object result = method.invoke(null, "   ");
                assertEquals(0, result, "Bei nur Leerzeichen sollte 0 zurückgegeben werden.");
            } catch (Exception e) {
                fail("Fehler beim Aufruf von countWords mit nur Leerzeichen: " + e.getMessage());
            }
        }

        @Test
        @Order(28)
        @DisplayName("Aufgabe 4: countWords mit einem Wort")
        void testCountWordsWithOneWord() {
            try {
                Method method = stringHelperClass.getDeclaredMethod("countWords", String.class);
                Object result = method.invoke(null, "Hallo");
                assertEquals(1, result, "Bei 'Hallo' sollte 1 zurückgegeben werden.");
            } catch (Exception e) {
                fail("Fehler beim Aufruf von countWords: " + e.getMessage());
            }
        }

        @Test
        @Order(29)
        @DisplayName("Aufgabe 4: countWords mit zwei Wörtern")
        void testCountWordsWithTwoWords() {
            try {
                Method method = stringHelperClass.getDeclaredMethod("countWords", String.class);
                Object result = method.invoke(null, "Hallo Welt");
                assertEquals(2, result, "Bei 'Hallo Welt' sollten 2 Wörter gezählt werden.");
            } catch (Exception e) {
                fail("Fehler beim Aufruf von countWords: " + e.getMessage());
            }
        }

        @Test
        @Order(30)
        @DisplayName("Aufgabe 4: countWords mit mehreren Leerzeichen")
        void testCountWordsWithMultipleSpaces() {
            try {
                Method method = stringHelperClass.getDeclaredMethod("countWords", String.class);
                Object result = method.invoke(null, "  Hallo   Welt  ");
                assertEquals(2, result, "Bei '  Hallo   Welt  ' sollten 2 Wörter gezählt werden.");
            } catch (Exception e) {
                fail("Fehler beim Aufruf von countWords: " + e.getMessage());
            }
        }

        // ========== AUFGABE 5: BankAccount ==========

        /*@Test
        @Order(31)
        @DisplayName("Aufgabe 5: Klasse BankAccount existiert")
        void testBankAccountClassExists() {
            assertNotNull(bankAccountClass, "Klasse BankAccount nicht gefunden.");
        }*/

        /*@Test
        @Order(32)
        @DisplayName("Aufgabe 5: Konstruktor BankAccount(double) existiert")
        void testBankAccountConstructorExists() {
            try {
                Constructor<?> constructor = bankAccountClass.getDeclaredConstructor(double.class);
                assertNotNull(constructor, "Konstruktor BankAccount(double) nicht gefunden.");
            } catch (NoSuchMethodException e) {
                fail("Konstruktor BankAccount(double) nicht gefunden.");
            }
        }*/

        /*@Test
        @Order(33)
        @DisplayName("Aufgabe 5: Methode getBalance existiert")
        void testGetBalanceMethodExists() {
            try {
                Method method = bankAccountClass.getDeclaredMethod("getBalance");
                assertEquals(double.class, method.getReturnType(), "Rückgabetyp von getBalance muss double sein.");
                assertTrue(Modifier.isPublic(method.getModifiers()), "Methode getBalance muss public sein.");
            } catch (NoSuchMethodException e) {
                fail("Methode getBalance() nicht gefunden.");
            }
        }*/

        @Test
        @Order(34)
        @DisplayName("Aufgabe 5: Methode withdraw existiert")
        void testWithdrawMethodExists() {
            try {
                Method method = bankAccountClass.getDeclaredMethod("withdraw", double.class);
                assertEquals(void.class, method.getReturnType(), "Rückgabetyp von withdraw muss void sein.");
                assertTrue(Modifier.isPublic(method.getModifiers()), "Methode withdraw muss public sein.");
                Class<?>[] exceptions = method.getExceptionTypes();
                assertTrue(exceptions.length >= 2, "Methode withdraw muss Exceptions deklarieren.");
            } catch (NoSuchMethodException e) {
                fail("Methode withdraw(double) nicht gefunden.");
            }
        }

        /*@Test
        @Order(35)
        @DisplayName("Aufgabe 5: Initialer Kontostand korrekt")
        void testBankAccountInitialBalance() {
            try {
                Constructor<?> constructor = bankAccountClass.getDeclaredConstructor(double.class);
                Object account = constructor.newInstance(500.0);
                Method getBalance = bankAccountClass.getDeclaredMethod("getBalance");
                Double balance = (Double) getBalance.invoke(account);
                assertEquals(500.0, balance, "Initialer Kontostand inkorrekt.");
            } catch (Exception e) {
                fail("Fehler beim Testen des initialen Kontostands: " + e.getMessage());
            }
        }*/

        @Test
        @Order(36)
        @DisplayName("Aufgabe 5: withdraw mit negativem Betrag wirft IllegalArgumentException")
        void testWithdrawNegativeAmount() {
            try {
                Constructor<?> constructor = bankAccountClass.getDeclaredConstructor(double.class);
                Object account = constructor.newInstance(500.0);
                Method withdraw = bankAccountClass.getDeclaredMethod("withdraw", double.class);

                assertThrows(InvocationTargetException.class, () -> {
                    withdraw.invoke(account, -50.0);
                });

                try {
                    withdraw.invoke(account, -50.0);
                    fail("IllegalArgumentException erwartet bei negativem Betrag.");
                } catch (InvocationTargetException e) {
                    assertTrue(e.getCause() instanceof IllegalArgumentException,
                            "IllegalArgumentException erwartet bei negativem Betrag.");
                }
            } catch (Exception e) {
                fail("Fehler beim Test: " + e.getMessage());
            }
        }

        @Test
        @Order(37)
        @DisplayName("Aufgabe 5: withdraw mit Betrag > MAX_WITHDRAWAL wirft IllegalArgumentException")
        void testWithdrawExceedsMaxWithdrawal() {
            try {
                Constructor<?> constructor = bankAccountClass.getDeclaredConstructor(double.class);
                Object account = constructor.newInstance(2000.0);
                Method withdraw = bankAccountClass.getDeclaredMethod("withdraw", double.class);

                try {
                    withdraw.invoke(account, 1500.0);
                    fail("IllegalArgumentException erwartet bei Betrag > MAX_WITHDRAWAL.");
                } catch (InvocationTargetException e) {
                    assertTrue(e.getCause() instanceof IllegalArgumentException,
                            "IllegalArgumentException erwartet bei Betrag > MAX_WITHDRAWAL.");
                }
            } catch (Exception e) {
                fail("Fehler beim Test: " + e.getMessage());
            }
        }

        @Test
        @Order(38)
        @DisplayName("Aufgabe 5: withdraw mit unzureichendem Guthaben wirft IllegalStateException")
        void testWithdrawInsufficientBalance() {
            try {
                Constructor<?> constructor = bankAccountClass.getDeclaredConstructor(double.class);
                Object account = constructor.newInstance(100.0);
                Method withdraw = bankAccountClass.getDeclaredMethod("withdraw", double.class);

                try {
                    withdraw.invoke(account, 200.0);
                    fail("IllegalStateException erwartet bei unzureichendem Guthaben.");
                } catch (InvocationTargetException e) {
                    assertTrue(e.getCause() instanceof IllegalStateException,
                            "IllegalStateException erwartet bei unzureichendem Guthaben.");
                }
            } catch (Exception e) {
                fail("Fehler beim Test: " + e.getMessage());
            }
        }

        @Test
        @Order(39)
        @DisplayName("Aufgabe 5: Erfolgreiche Abhebung reduziert Kontostand")
        void testWithdrawSuccess() {
            try {
                Constructor<?> constructor = bankAccountClass.getDeclaredConstructor(double.class);
                Object account = constructor.newInstance(500.0);
                Method withdraw = bankAccountClass.getDeclaredMethod("withdraw", double.class);
                Method getBalance = bankAccountClass.getDeclaredMethod("getBalance");

                withdraw.invoke(account, 200.0);
                Double balance = (Double) getBalance.invoke(account);
                assertEquals(300.0, balance, "Kontostand nach Abhebung inkorrekt.");
            } catch (Exception e) {
                fail("Fehler beim Test erfolgreicher Abhebung: " + e.getMessage());
            }
        }

       /* @Test
        @Order(40)
        @DisplayName("Aufgabe 5: Mehrfache Abhebungen funktionieren korrekt")
        void testMultipleWithdrawals() {
            try {
                Constructor<?> constructor = bankAccountClass.getDeclaredConstructor(double.class);
                Object account = constructor.newInstance(1000.0);
                Method withdraw = bankAccountClass.getDeclaredMethod("withdraw", double.class);
                Method getBalance = bankAccountClass.getDeclaredMethod("getBalance");

                withdraw.invoke(account, 300.0);
                assertEquals(700.0, (Double) getBalance.invoke(account), "Kontostand nach erster Abhebung inkorrekt.");

                withdraw.invoke(account, 200.0);
                assertEquals(500.0, (Double) getBalance.invoke(account), "Kontostand nach zweiter Abhebung inkorrekt.");
            } catch (Exception e) {
                fail("Fehler beim Test mehrfacher Abhebungen: " + e.getMessage());
            }
        }*/

        // ========== AUFGABE 6: PasswordValidator ==========

        /*@Test
        @Order(41)
        @DisplayName("Aufgabe 6: Klasse PasswordValidator existiert")
        void testPasswordValidatorClassExists() {
            assertNotNull(passwordValidatorClass, "Klasse PasswordValidator nicht gefunden.");
        }*/

        @Test
        @Order(42)
        @DisplayName("Aufgabe 6: Methode validate existiert")
        void testValidateMethodExists() {
            try {
                Method method = passwordValidatorClass.getDeclaredMethod("validate", String.class);
                assertEquals(boolean.class, method.getReturnType(), "Rückgabetyp von validate muss boolean sein.");
                assertTrue(Modifier.isStatic(method.getModifiers()), "Methode validate muss static sein.");
                assertTrue(Modifier.isPublic(method.getModifiers()), "Methode validate muss public sein.");
            } catch (NoSuchMethodException e) {
                fail("Methode validate(String) nicht gefunden.");
            }
        }

        @Test
        @Order(43)
        @DisplayName("Aufgabe 6: validate mit null wirft IllegalArgumentException")
        void testValidateWithNull() {
            try {
                Method method = passwordValidatorClass.getDeclaredMethod("validate", String.class);

                try {
                    method.invoke(null, (Object) null);
                    fail("IllegalArgumentException erwartet bei null-Passwort.");
                } catch (InvocationTargetException e) {
                    assertTrue(e.getCause() instanceof IllegalArgumentException,
                            "IllegalArgumentException erwartet bei null-Passwort.");
                    assertEquals("Password ist null", e.getCause().getMessage(),
                            "Fehlermeldung inkorrekt bei null-Passwort.");
                }
            } catch (Exception e) {
                fail("Fehler beim Test: " + e.getMessage());
            }
        }

        @Test
        @Order(44)
        @DisplayName("Aufgabe 6: validate mit zu kurzem Passwort wirft SecurityException")
        void testValidateWithShortPassword() {
            try {
                Method method = passwordValidatorClass.getDeclaredMethod("validate", String.class);

                try {
                    method.invoke(null, "Test1!");
                    fail("SecurityException erwartet bei zu kurzem Passwort.");
                } catch (InvocationTargetException e) {
                    assertTrue(e.getCause() instanceof SecurityException,
                            "SecurityException erwartet bei zu kurzem Passwort.");
                    assertEquals("Password hat nicht die erforderliche Länge", e.getCause().getMessage(),
                            "Fehlermeldung inkorrekt bei zu kurzem Passwort.");
                }
            } catch (Exception e) {
                fail("Fehler beim Test: " + e.getMessage());
            }
        }

        @Test
        @Order(45)
        @DisplayName("Aufgabe 6: validate ohne Großbuchstaben wirft SecurityException")
        void testValidateWithoutUppercase() {
            try {
                Method method = passwordValidatorClass.getDeclaredMethod("validate", String.class);

                try {
                    method.invoke(null, "test1234!");
                    fail("SecurityException erwartet bei fehlendem Großbuchstaben.");
                } catch (InvocationTargetException e) {
                    assertTrue(e.getCause() instanceof SecurityException,
                            "SecurityException erwartet bei fehlendem Großbuchstaben.");
                    assertEquals("Password hat nicht die erforderlichen Zeichen", e.getCause().getMessage(),
                            "Fehlermeldung inkorrekt.");
                }
            } catch (Exception e) {
                fail("Fehler beim Test: " + e.getMessage());
            }
        }

        @Test
        @Order(46)
        @DisplayName("Aufgabe 6: validate ohne Ziffer wirft SecurityException")
        void testValidateWithoutDigit() {
            try {
                Method method = passwordValidatorClass.getDeclaredMethod("validate", String.class);

                try {
                    method.invoke(null, "Testtest!");
                    fail("SecurityException erwartet bei fehlender Ziffer.");
                } catch (InvocationTargetException e) {
                    assertTrue(e.getCause() instanceof SecurityException,
                            "SecurityException erwartet bei fehlender Ziffer.");
                    assertEquals("Password hat nicht die erforderlichen Zeichen", e.getCause().getMessage(),
                            "Fehlermeldung inkorrekt.");
                }
            } catch (Exception e) {
                fail("Fehler beim Test: " + e.getMessage());
            }
        }

        @Test
        @Order(47)
        @DisplayName("Aufgabe 6: validate ohne Sonderzeichen wirft SecurityException")
        void testValidateWithoutSpecialChar() {
            try {
                Method method = passwordValidatorClass.getDeclaredMethod("validate", String.class);

                try {
                    method.invoke(null, "Test1234");
                    fail("SecurityException erwartet bei fehlendem Sonderzeichen.");
                } catch (InvocationTargetException e) {
                    assertTrue(e.getCause() instanceof SecurityException,
                            "SecurityException erwartet bei fehlendem Sonderzeichen.");
                    assertEquals("Password hat nicht die erforderlichen Zeichen", e.getCause().getMessage(),
                            "Fehlermeldung inkorrekt.");
                }
            } catch (Exception e) {
                fail("Fehler beim Test: " + e.getMessage());
            }
        }

        @Test
        @Order(48)
        @DisplayName("Aufgabe 6: Gültiges Passwort gibt true zurück")
        void testValidateWithValidPassword() {
            try {
                Method method = passwordValidatorClass.getDeclaredMethod("validate", String.class);
                Boolean result = (Boolean) method.invoke(null, "Test1234!");
                assertTrue(result, "Gültiges Passwort sollte true zurückgeben.");
            } catch (Exception e) {
                fail("Fehler beim Test mit gültigem Passwort: " + e.getMessage());
            }
        }

        @Test
        @Order(49)
        @DisplayName("Aufgabe 6: Gültiges Passwort mit verschiedenen Sonderzeichen")
        void testValidateWithDifferentSpecialChars() {
            try {
                Method method = passwordValidatorClass.getDeclaredMethod("validate", String.class);

                assertTrue((Boolean) method.invoke(null, "Pass1234!"), "Passwort mit ! sollte gültig sein.");
                assertTrue((Boolean) method.invoke(null, "Pass1234?"), "Passwort mit ? sollte gültig sein.");
                assertTrue((Boolean) method.invoke(null, "Pass1234#"), "Passwort mit # sollte gültig sein.");
                assertTrue((Boolean) method.invoke(null, "Pass1234$"), "Passwort mit $ sollte gültig sein.");
            } catch (Exception e) {
                fail("Fehler beim Test mit verschiedenen Sonderzeichen: " + e.getMessage());
            }
        }

        @Test
        @Order(50)
        @DisplayName("Aufgabe 6: Komplexes gültiges Passwort")
        void testValidateWithComplexPassword() {
            try {
                Method method = passwordValidatorClass.getDeclaredMethod("validate", String.class);
                Boolean result = (Boolean) method.invoke(null, "MyP@ssw0rd123!");
                assertTrue(result, "Komplexes gültiges Passwort sollte true zurückgeben.");
            } catch (Exception e) {
                fail("Fehler beim Test mit komplexem Passwort: " + e.getMessage());
            }
        }

}