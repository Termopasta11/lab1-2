package lab12;

import java.util.Scanner;

public class Candidate {
    private String surname;
    private String birthDate;
    private int votes;

    public Candidate(String surname, String birthDate, int votes) {
        this.setSurname(surname);
        this.setBirthDate(birthDate);
        this.setVotes(votes);
    }

    // Конструктор с передачей общего Scanner (используется из CandidateService)
    public Candidate(Scanner sc) {
        System.out.print("Фамилия : ");
        this.setSurname(sc.nextLine());
        System.out.print("\tДата рождения : ");
        this.setBirthDate(sc.nextLine());
        System.out.print("\tКоличество голосов : ");
        this.setVotes(sc.nextInt());
        sc.nextLine(); // очистка буфера после числа
    }

    // Старый конструктор (если где-то вызывается без параметров)
    public Candidate() {
        Scanner sc = new Scanner(System.in, "cp1251");
        System.out.print("Фамилия : ");
        this.setSurname(sc.nextLine());
        System.out.print("\tДата рождения : ");
        this.setBirthDate(sc.nextLine());
        System.out.print("\tКоличество голосов : ");
        this.setVotes(sc.nextInt());
        sc.nextLine();
    }

    public String toString() {
        return String.format(" Кандидат: %s ==> дата рождения: %s \t голосов = %d ",
                surname, birthDate, votes);
    }

    public String getSurname() { return this.surname; }

    public void setSurname(String value) {
        if (CandidateService.isValidSurname(value)) {
            this.surname = value.trim();
        } else {
            System.out.println("Недопустимое значение ! (фамилия должна содержать только буквы, пробел, дефис или точку, без цифр)");
        }
    }

    public String getBirthDate() { return this.birthDate; }

    public void setBirthDate(String birthDate) {
        if (CandidateService.isValidBirthDate(birthDate)) {
            this.birthDate = birthDate.trim();
        } else {
            System.out.println("Недопустимое значение ! (дата должна быть в формате ДД.ММ.ГГГГ)");
        }
    }

    public int getVotes() { return this.votes; }

    public void setVotes(int votes) {
        if (CandidateService.isValidVotes(votes)) {
            this.votes = votes;
        } else {
            System.out.println("Недопустимое значение ! (количество голосов не может быть отрицательным)");
        }
    }
}