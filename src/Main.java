public class Main {
    public static void main(String[] args) {
        System.out.println("Задача №1");
        String firstName = "Ivan";
        String middleName = "Ivanovich";
        String lastName = "Ivanov";
        String fullName = lastName + " " + firstName + " " + middleName;
        System.out.println("Ф.И.О. сотрудника - " + fullName);
        System.out.println("Задача №2");
        String fullNameUpper = fullName.toUpperCase();
        System.out.println("Данные Ф.И.О. сотрудника для заполнения отчета - " + fullNameUpper);
        System.out.println("Задача №3");
        String fullName3 = "Иванов Семён Семёнович";
        String fullNameCorrect = fullName3.replace('ё', 'е');
        System.out.println("Данные Ф. И. О. сотрудника — " + fullNameCorrect);
    }
}