import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.sql.Date;
import java.util.*;

public class Main {
    private static final Scanner input = new Scanner(System.in);
    private static final University uni = new University("Университетская информационная система");

    static String read(String prompt) {
        System.out.print(prompt + ": ");
        String value = input.nextLine().strip();
        if (value.isEmpty()) throw new IllegalArgumentException("Пустое поле");
        return value;
    }

    static int number(String prompt) {
        return Integer.parseInt(read(prompt));
    }

    static <T> T choose(List<T> list) {
        if (list.isEmpty()) throw new IllegalArgumentException("Список пуст");
        for (int i = 0; i < list.size(); i++)
            System.out.println((i + 1) + ") " + list.get(i));
        int i = number("Выберите номер строки");
        if (i < 1 || i > list.size()) throw new IllegalArgumentException("Нет такой строки");
        return list.get(i - 1);
    }

    static <T extends Employee> T employee(Class<T> type) {
        return choose(uni._unnamed_Employee_.stream().filter(type::isInstance).map(type::cast).toList());
    }

    static void demo() {
        Faculty f = new Faculty("ФГМН");
        Institute i = new Institute("Информатика", "Корпус 1");
        Lecturer l = new Lecturer(101, "Ирина Орлова", "irina@example.org", "Моделирование");
        AdministrativeEmployee a = new AdministrativeEmployee(102, "Андрей Власов", "a@example.org");
        uni.addEmployee(l);
        uni.addEmployee(a);
        uni.addFaculty(f);
        f.assignDean(a);
        f.addInstitute(i);
        i.addResearchAssociate(l);
        Course c = new Course(1, "Основы UML", 4);
        uni.addCourse(c);
        l.assignCourse(c);
        Project p = new Project("Цифровой кампус", Date.valueOf("2026-01-01"), Date.valueOf("2026-12-31"));
        uni.addProject(p);
        l.joinProject(p, 20);
    }

    static void execute(int action) {
        switch (action) {
            case 1 -> {
                switch (number("1 — добавить факультет, 2 — добавить кафедру")) {
                    case 1 -> uni.addFaculty(new Faculty(read("Факультет")));
                    case 2 -> choose(uni._unnamed_Faculty_).addInstitute(new Institute(read("Кафедра"), read("Адрес")));
                    default -> throw new IllegalArgumentException("Нет такого действия");
                }
            }
            case 2 -> {
                int role = number("1 — администрация, 2 — научный сотрудник, 3 — преподаватель");
                int code = number("Социальный код");
                String name = read("Имя");
                String email = read("Почта");
                Employee e = switch (role) {
                    case 1 -> new AdministrativeEmployee(code, name, email);
                    case 2 -> new ResearchAssociate(code, name, email, read("Область исследований"));
                    case 3 -> new Lecturer(code, name, email, read("Область исследований"));
                    default -> throw new IllegalArgumentException("Неизвестная роль");
                };
                uni.addEmployee(e);
            }
            case 3 -> {
                Faculty f = choose(uni._unnamed_Faculty_);
                f.assignDean(employee(Employee.class));
                System.out.println("Декан факультета " + f + " — " + f.getDean());
            }
            case 4 -> {
                Institute i = choose(choose(uni._unnamed_Faculty_)._unnamed_Institute_);
                i.addResearchAssociate(employee(ResearchAssociate.class));
            }
            case 5 -> uni.addProject(new Project(read("Название проекта"),
                    Date.valueOf(LocalDate.parse(read("Начало (ГГГГ-ММ-ДД)"))),
                    Date.valueOf(LocalDate.parse(read("Окончание (ГГГГ-ММ-ДД)")))));
            case 6 -> uni.addCourse(new Course(number("ID курса"), read("Название"),
                    Float.parseFloat(read("Часов в неделю").replace(',', '.'))));
            case 7 -> System.out.println("Всего сотрудников: " + uni.getEmployeeCount());
            case 8 -> employee(Lecturer.class).assignCourse(choose(uni._unnamed_Course_));
            case 9 -> {
                ResearchAssociate r = employee(ResearchAssociate.class);
                Project p = choose(uni._unnamed_Project_);
                int hours = number("Часы участия");
                r.joinProject(p, hours);
                System.out.println(r + " — " + p + ", " + hours + " ч.");
            }
            case 10 -> {
                Lecturer l = employee(Lecturer.class);
                l._teaches.forEach(System.out::println);
                System.out.println("Нагрузка: " + l.getWeeklyHours() + " ч/нед.");
            }
            default -> throw new IllegalArgumentException("Нет такого пункта");
        }
        if (action != 7 && action != 10) System.out.println("Данные сохранены до завершения программы.");
    }

    public static void main(String[] args) {
        if (args.length == 0 || !args[0].equals("--empty")) demo();
        System.out.println(uni);
        while (true) {
            System.out.println("""
                    1. Факультеты и кафедры       6. Добавить курс
                    2. Добавить сотрудника        7. Численность сотрудников
                    3. Назначить декана           8. Назначить преподавателя на курс
                    4. Закрепить за кафедрой      9. Зарегистрировать участие в проекте
                    5. Добавить проект           10. Мои курсы и недельная нагрузка
                    0. Выход""");
            try {
                int action = number("Действие");
                if (action == 0) break;
                execute(action);
            } catch (NoSuchElementException e) {
                break;
            } catch (NumberFormatException e) {
                System.out.println("Ошибка ввода числа");
            } catch (DateTimeParseException e) {
                System.out.println("Проверьте дату и формат ГГГГ-ММ-ДД");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
