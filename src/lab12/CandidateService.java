package lab12;

import java.util.Scanner;

public class CandidateService {
    private static Candidate[] candidates;
    private static int totalVoters;

    static {
        candidates = new Candidate[] {
                new Candidate("Иванов И.И.", "12.05.1980", 120),
                new Candidate("Петров П.П.", "23.08.1975", 95),
                new Candidate("Сидоров С.С.", "01.01.1990", 60)
        };
        totalVoters = 300;
    }

    // Посимвольная проверка фамилии: только буквы, пробел, дефис, точка; без цифр
    public static boolean isValidSurname(String value) {
        if (value == null) return false;
        String s = value.trim();
        if (s.length() < 2 || s.length() > 50) return false;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            boolean isLetter = (ch >= 'А' && ch <= 'Я') || (ch >= 'а' && ch <= 'я')
                    || ch == 'Ё' || ch == 'ё'
                    || (ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z');
            boolean isAllowed = ch == ' ' || ch == '-' || ch == '.';
            if (!isLetter && !isAllowed) {
                return false;
            }
        }
        return true;
    }

    public static boolean isValidBirthDate(String value) {
        if (value == null) return false;
        String s = value.trim();
        if (s.length() != 10) return false;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (i == 2 || i == 5) {
                if (ch != '.') return false;
            } else {
                if (ch < '0' || ch > '9') return false;
            }
        }
        return true;
    }

    public static boolean isValidVotes(int value) {
        return value >= 0;
    }

    public static int getTotalVoters() { return totalVoters; }

    public static void setTotalVoters(int value) {
        if (value <= 0) System.out.println("Недопустимое значение !");
        else totalVoters = value;
    }

    public static void printCandidates() {
        System.out.println("\nХарактеристики кандидатов:");
        for (Candidate c : candidates) System.out.println(c);
    }

    public static void checkViolations() {
        int sumVotes = 0;
        for (Candidate c : candidates) sumVotes += c.getVotes();
        System.out.println("\nСумма голосов всех кандидатов = " + sumVotes);
        System.out.println("Общее количество избирателей = " + totalVoters);
        if (sumVotes > totalVoters)
            System.out.println(">>> Обнаружены нарушения в ходе выборов !");
        else
            System.out.println(">>> Нарушений не выявлено.");
    }

    public static void checkRepeatElection() {
        double threshold = totalVoters / 3.0;
        boolean hasLeader = false;
        for (Candidate c : candidates) {
            if (c.getVotes() > threshold) {
                hasLeader = true;
                break;
            }
        }
        System.out.println("\nПорог для победы (1/3 от " + totalVoters + ") = " + threshold);
        if (!hasLeader)
            System.out.println(">>> Требуется проведение повторных выборов !");
        else
            System.out.println(">>> Повторные выборы не требуются.");
    }

    public static void sortByVotesDesc() {
        Candidate[] arr = candidates;
        for (int i = 0; i < arr.length - 1; i++)
            for (int j = 0; j < arr.length - 1 - i; j++)
                if (arr[j].getVotes() < arr[j + 1].getVotes()) {
                    Candidate rab = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = rab;
                }
        System.out.println("\nОтсортированный список по убыванию голосов:");
        for (Candidate c : arr) System.out.println(c);
    }

    public static void fillCandidates() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Введите общее количество избирателей=> ");
        if (sc.hasNextInt()) {
            setTotalVoters(sc.nextInt());
            sc.nextLine();
        } else {
            sc.nextLine();
            System.out.println("Недопустимое значение ! (введите целое число)");
        }

        System.out.println("Введите количество новых кандидатов=> ");
        int n = 0;
        if (sc.hasNextInt()) {
            n = sc.nextInt();
            sc.nextLine();
        } else {
            sc.nextLine();
            System.out.println("Недопустимое значение ! (введите целое число)");
        }

        if (n <= 0) return;

        Candidate[] oldArr = candidates;
        Candidate[] arr = new Candidate[oldArr.length + n];

        for (int i = 0; i < oldArr.length; i++) {
            arr[i] = oldArr[i];
        }

        System.out.println("Введите информацию о новых кандидатах: ");
        for (int i = 0; i < n; i++) {
            System.out.println("Кандидат " + (oldArr.length + i + 1) + "=>");
            arr[oldArr.length + i] = new Candidate(sc);
        }

        candidates = arr;
    }

    public static Candidate searchBySurname(String surname) {
        System.out.println("Поиск кандидата: " + surname);
        for (int i = 0; i < candidates.length; i++) {
            if (candidates[i].getSurname().equals(surname)) {
                return candidates[i];
            }
        }
        return null;
    }

    public static boolean removeBySurname(String surname) {
        for (int i = 0; i < candidates.length; i++) {
            if (candidates[i].getSurname().equalsIgnoreCase(surname)) {
                Candidate[] n = new Candidate[candidates.length - 1];
                for (int j = 0, k = 0; j < candidates.length; j++)
                    if (j != i) n[k++] = candidates[j];
                candidates = n;
                return true;
            }
        }
        return false;
    }

    public static Candidate findBySurname(String surname) {
        for (Candidate c : candidates)
            if (c.getSurname().equalsIgnoreCase(surname)) return c;
        return null;
    }

    public static int count() {
        return candidates.length;
    }
}