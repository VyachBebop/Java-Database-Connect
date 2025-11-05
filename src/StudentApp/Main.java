package StudentApp;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

//        try {
//            Connection conn = DBUtil.getConnection();
//            System.out.println("Подключение работает!");
//            conn.close();
//        } catch (Exception e) {
//            System.out.println("Ошибка подключения!");
//        }

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n=== STUDENT MANAGEMENT SYSTEM ===");
            System.out.println("1. Показать всех студентов");
            System.out.println("2. Найти студента по ID");
            System.out.println("3. Добавить нового студента");
            System.out.println("4. Обновить данные студента");
            System.out.println("5. Удалить студента");
            System.out.println("6. Поиск по имени/фамилии");
            System.out.println("7. Поиск по email");
            System.out.println("8. Фильтр по возрасту");
            System.out.println("0. Выход");
            System.out.print("Выбери действие: ");

            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1 -> {
                    List<Student> all = dao.getAllStudents();
                    if (all.isEmpty()) System.out.println("Нет студентов в базе.");
                    else all.forEach(System.out::println);
                }
                case 2 -> {
                    System.out.print("Введите ID: ");
                    int id = Integer.parseInt(sc.nextLine());
                    Student s = dao.getStudentById(id);
                    if (s != null) System.out.println(s);
                    else System.out.println("Студент не найден.");
                }
                case 3 -> addStudentFromConsole();
                case 4 -> updateStudentFromConsole(dao, sc);
                case 5 -> deleteStudentByIdFromConsole(dao, sc);
                case 6 -> {
                    System.out.print("Введите имя или фамилию: ");
                    String name = sc.nextLine();
                    List<Student> list = dao.searchByNameOrSurname(name);
                    if (list.isEmpty()) System.out.println("Ничего не найдено.");
                    else list.forEach(System.out::println);
                }
                case 7 -> {
                    System.out.print("Введите email: ");
                    String email = sc.nextLine();
                    Student s = dao.searchByEmail(email);
                    if (s != null) System.out.println(s);
                    else System.out.println("Студент не найден.");
                }
                case 8 -> {
                    System.out.print("Введите минимальный возраст: ");
                    int min = Integer.parseInt(sc.nextLine());
                    System.out.print("Введите максимальный возраст: ");
                    int max = Integer.parseInt(sc.nextLine());
                    List<Student> list = dao.filterByAge(min, max);
                    if (list.isEmpty()) System.out.println("Нет студентов в этом диапазоне.");
                    else list.forEach(System.out::println);
                }
                case 0 -> {
                    System.out.println("Выход из программы...");
                    return;
                }
                default -> System.out.println("Неверный выбор!");
            }
        }




    }



    public static void addStudentFromConsole() {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        System.out.print("Id: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Surname: ");
        String surname = sc.nextLine();

        System.out.print("Age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Phone: ");
        String phone = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        Student s = new Student(id, name, surname, age, phone, email);

        boolean ok = dao.addStudent(s);
        if (ok) System.out.println("Студент добавлен!");
        else System.out.println("Не удалось добавить студента.");
    }


    public static void updateStudentFromConsole(StudentDAO dao, Scanner sc) {
        System.out.print("Введите ID студента, которого хотите изменить: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.print("Новое имя: ");
        String name = sc.nextLine();

        System.out.print("Новая фамилия: ");
        String surname = sc.nextLine();

        System.out.print("Новый возраст: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Новый телефон: ");
        String phone = sc.nextLine();

        System.out.print("Новый email: ");
        String email = sc.nextLine();

        Student s = new Student(id, name, surname, age, phone, email);

        boolean ok = dao.updateStudent(s);
        if (ok) System.out.println("Данные студента обновлены!");
        else System.out.println("Ошибка при обновлении.");



    }


    public static void deleteStudentByIdFromConsole(StudentDAO dao, Scanner sc) {
        System.out.print("Введите ID студента, которого хотите удалить: ");
        int id = Integer.parseInt(sc.nextLine());

        boolean ok = dao.deleteById(id);
        if (ok) System.out.println("Студент успешно удалён!");
        else System.out.println("Не удалось удалить (возможно, ID не найден).");
    }

}