package pl.kurs;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {



        /*List<Employee> employees = List.of(
                new Employee("Nowak"),
                new Employee("Kowalski"),
                new Employee("LongestSurname")
        );

        Employee result = findEmployeeWithLongestSurname(employees);
        System.out.println(result);*/

        // Stwórz plik z 5 liczbami, odczytaj go i policz ich sumę.

        /*Path path = Path.of("src/main/java/pl/kurs/numbers.txt");

        try (Stream<String> lines = Files.lines(path)) {

            int sum = lines
                    .map(String::trim)
                    .filter(line -> !line.isEmpty())
                    .mapToInt(Integer::parseInt)
                    .sum();

            System.out.println("Suma liczb: " + sum);

        } catch (IOException e) {
            System.out.println("Błąd odczytu pliku: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println("Plik zawiera nieprawidłowe dane!");
        }*/

        /*List<String> words = Arrays.asList("ala", "banan", "Ananas", null, "kot");

        String result = findWordWithMostA(words);

        System.out.println(result);*/

        // Stwórz tablicę Stringów i wyświetl te, które zaczynają się lub kończą na literke A.

        //        String[] words = {"Ad","Monika", null, "Dom","Kawa", "adam"};
        //
        //        Arrays.stream(words)
        //                .filter(Objects::nonNull)
        //                .filter(word -> word.toLowerCase().startsWith("a") || word.toLowerCase().endsWith("a"))
        //                .forEach(System.out::println);

       /* int[] numbers = {2, 7, 14, 22, 10, 33, 3};
        int[] numbersNegative = {-2, 20}; // nie dziala dla ujemnych
        int[] numbersEmpty = {}; // nie dziala dla pustej
        int[] numbersNull = null;


        System.out.println(findMax(numbers));
        System.out.println(findMax(numbersNegative));*/
        //        System.out.println(findMax(numbersEmpty));
        //        System.out.println(findMax(numbersNull));
        //        List<Integer> numbers = List.of();
        //
        //        int result = findNumber(numbers);
        //        System.out.println(result);

        // ---------------------------------------------------------------------------------------------------------

        // Zadanie 1.

        /*List<Integer> numbers = Arrays.asList(12, null, 29, 5, -89, 55);
        List<Integer> result = greaterThan10(numbers);
        System.out.println(result);*/

        // Zadanie 2.

       /* List<Integer> input = Arrays.asList(12, null, 99, 305, 7);
        int result = findNumberWithMaxSum(input);
        System.out.println(result);*/

        // Zadanie 3.
/*
        List<List<String>> input = List.of(
                List.of("kot", "pies"),
                List.of("słoń", "żyrafa"),
                List.of("hipopotam")
        );

        String result = findLongestWord(input);
        System.out.println(result);
*/
        // Zadanie 4.

        List<String> list= List.of("2", "-24", "23a", "bc", "11");
        List<String> result = filterOnlyNumbers(list);
        System.out.println(result);


    }

    // napisz metode ktora przyjmuje liste Integerow, zwraca z tej listy liczbe z najwieksza iloscia cyfr nieparzystych
    // [222, 123, 5, 164, 57] -> 123

    // 345 -> 2
    //    private static int countNumbers(Integer number) {
    //        int count = 0;
    //
    //        int n = Math.abs(number);
    //
    //        while (n > 0) {
    //            if ((n % 10) % 2 != 0) {
    //                count++;
    //            }
    //            n /= 10;
    //        }
    //        return count;
    //    }
    //
    //    public static int findNumber(List<Integer> numbers) {
    //        return Optional.ofNullable(numbers)
    //                .orElseGet(Collections::emptyList)
    //                .stream()
    //                .filter(Objects::nonNull)
    //                .filter(n -> countNumbers(n) > 0)
    //                .max(Comparator.comparing(Main::countNumbers))
    //                .orElseThrow(() -> new IllegalArgumentException("Brak cyfr nieparzystych w liczbach"));
    //    }

    // Napisz metodę, która znajdzie największą nieparzystą liczbę z tablicy

    //        public static int findMax ( int[] numbers){
    //        if (numbers == null || numbers.length == 0) {
    //            throw new IllegalArgumentException("tablica jest null albo pusta");
    //        }
    //            return Arrays.stream(numbers)
    //                    .filter(n -> n % 2 != 0)
    //                    .max()
    //                    .orElseThrow(() -> new IllegalArgumentException("brak nieparzystych"));
    //        }

    /*public static int findMax(int[] numbers) {
        return Optional.ofNullable(numbers)
                .map(Arrays::stream)
                .orElseGet(IntStream::empty)
                .filter(n -> n % 2 != 0)
                .max()
                .orElseThrow(() -> new IllegalArgumentException("brak nieparzystych"));
    }*/

    //    Napisz metodę, która znajdzie wyraz który ma najwięcej literek A z listy.

   /* public static String findWordWithMostA(List<String> words) {
        return Optional.ofNullable(words)
                 .orElseGet(Collections::emptyList)
                .stream()
                .filter(word -> word != null && !word.isEmpty())
                .max(Comparator.comparingLong(Main::countA))
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Brak poprawnych słów"
                        )
                );
    }

    private static long countA(String word) {
        return word.toLowerCase()
                .chars()
                .filter(c -> c == 'a')
                .count();
    }*/

    // stworz klase Employee z polem surname i Napisz metodę, która znajduje pracownika o najdłuższym nazwisku.

  /*  public static Employee findEmployeeWithLongestSurname(List<Employee> employees) {
        return Optional.ofNullable(employees)
                .orElseGet(Collections::emptyList)
                .stream()
                .filter(Objects::nonNull)
                .filter(e -> e.getSurname() != null && !e.getSurname().isBlank())
                .max(Comparator.comparingInt(e -> e.getSurname().length()))
                .orElse(null);
    }*/

    // ------------------------------------------------------------------------------------------------------

    // napisz metode ktora przyjmuje liste integerow i zwraca z tej listy liczby, ktorych suma cyfr jest wieksza niz 10

    // +

    // napisz metode ktora przyjmuje liste integerow i zwraca z tej listy liczbę, ktorej suma cyfr jest najwieksza

    public static List<Integer> greaterThan10(List<Integer> numbers) {
        return Optional.ofNullable(numbers)
                .orElseGet(Collections::emptyList)
                .stream()
                .filter(Objects::nonNull)
                .filter(n -> sumOfNumbers(n) > 10)
                .collect(Collectors.toList());
    }

    public static int findNumberWithMaxSum(List<Integer> numbers) {
        return Optional.ofNullable(numbers)
                .orElseGet(Collections::emptyList)
                .stream()
                .filter(Objects::nonNull)
                .max(Comparator.comparingInt(Main::sumOfNumbers))
                .orElseThrow(() -> new IllegalArgumentException("Brak poprawnych liczb"));
    }

    private static int sumOfNumbers(int number) {
        int sum = 0;
        number = Math.abs(number);

        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        return sum;
    }

    // napisz metode, która zwraca najdłuzszy wyraz, a przyjmuje liste list Stringow

    public static String findLongestWord(List<List<String>> lists) {
        return Optional.ofNullable(lists)
                .orElseGet(Collections::emptyList)
                .stream()
                .filter(Objects::nonNull)
                .flatMap(List::stream)
                .filter(Objects::nonNull)
                .max(Comparator.comparingInt(String::length))
                .orElseThrow();
    }


    // napisz metode, ktora przyjmuje liste stringow i zwraca te w ktorych sa same cyfry ["2", "24", "23a", "bc", 11]
    // 2 24 11

   public static List<String> filterOnlyNumbers(List<String> values) {
        return Optional.ofNullable(values)
                .orElseGet(Collections::emptyList)
                .stream()
                .filter(Objects::nonNull)
                .filter(s -> s.matches("-?\\d+"))
                .toList();
    }

}