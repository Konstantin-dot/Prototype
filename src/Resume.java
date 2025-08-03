import java.util.ArrayList;
import java.util.List;

// Класс Resume представляет шаблон резюме с возможностью глубокого клонирования.
public class Resume implements Cloneable {
    private String name;
    private String position;
    private List<String> skills;

    // Конструктор с имитацией дорогой операции
    public Resume(String name, String position, List<String> skills) {
        System.out.println("Создание базового резюме... (имитация дорогой операции)");
        try {
            Thread.sleep(1000); // имитация тяжелой операции
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        this.name = name;
        this.position = position;
        this.skills = new ArrayList<>(skills);
    }

    // Метод глубокого клонирования резюме
    @Override
    public Resume clone() {
        try {
            Resume cloned = (Resume) super.clone();
            cloned.skills = new ArrayList<>(this.skills); // глубокое копирование
            return cloned;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError();
        }
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return "Resume{" +
                "name='" + name + '\'' +
                ", position='" + position + '\'' +
                ", skills=" + skills +
                '}';
    }
}
