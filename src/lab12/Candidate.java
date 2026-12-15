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

    public Candidate(Scanner sc) {
        while (true) {
            System.out.print("Фамилия : ");
            String s = sc.nextLine();
            if (CandidateService.isValidSurname(s)) {
                this.setSurname(s);
                break;
            }
            System.out.println("Недопустимое значение ! (фамилия должна содержать только буквы, пробел, дефис или точку, без цифр)");
        }

        while (true) {
            System.out.print("\tДата рождения : ");
            String d = sc.nextLine();
            if (CandidateService.isValidBirthDate(d)) {
                this.setBirthDate(d);
                break;
            }
            System.out.println("Недопустимое значение ! (дата должна быть в формате ДД.ММ.ГГГГ)");
        }

        while (true) {
            System.out.print("\tКоличество голосов : ");
            if (sc.hasNextInt()) {
                int v = sc.nextInt();
                sc.nextLine();
                if (CandidateService.isValidVotes(v)) {
                    this.setVotes(v);
                    break;
                }
                System.out.println("Недопустимое значение ! (количество голосов не может быть отрицательным)");
            } else {
                sc.nextLine();
                System.out.println("Недопустимое значение ! (введите целое число)");
            }
        }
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