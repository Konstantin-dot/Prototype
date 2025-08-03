import java.util.Arrays;

// Демонстрация работы паттерна Prototype
public class Main {
    public static void main(String[] args) {
        // Эталон резюме (создаётся 1 раз с тяжёлым конструктором)
        Resume baseResume = new Resume(
                "Template",
                "Senior Java Developer",
                Arrays.asList("Java", "Spring", "Docker", "Microservices")
        );

        // Клонируем и изменяем только имя и позицию
        Resume junior = baseResume.clone();
        junior.setName("Alice");
        junior.setPosition("Junior Java Developer");

        Resume middle = baseResume.clone();
        middle.setName("Bob");
        middle.setPosition("Middle Java Developer");

        Resume senior = baseResume.clone();
        senior.setName("Charlie");
        senior.setPosition("Senior Java Developer");

        // Выводим все резюме
        System.out.println(junior);
        System.out.println(middle);
        System.out.println(senior);
    }
}
