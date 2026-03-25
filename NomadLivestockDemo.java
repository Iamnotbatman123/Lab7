import java.util.ArrayList;

// 1. Абстракт класс (Abstract class)
abstract class Livestock {
    String name;
    int age;

    public Livestock(String name, int age) {
        this.name = name;
        this.age = age;
    }

    abstract String makeSound();

    void graze() {
        System.out.println(name + " талбайд бэлчинэ.");
    }

    void graze(String food) {
        System.out.println(name + " " + food + "-ыг бэлчинэ.");
    }
}

// 2. Интерфейс (Interface)
interface WorkRole {
    String performTask();
}

// 3. Классууд (Classes)
// Морь класс
class Horse extends Livestock implements WorkRole {
    public Horse(String name, int age) {
        super(name, age);
    }

    @Override
    String makeSound() {
        return "Янцгаана!";
    }

    @Override
    public String performTask() {
        return "Морь талбайд уналгад хэрэглэгдэнэ.";
    }
}

// Хонь класс
class Sheep extends Livestock {
    public Sheep(String name, int age) {
        super(name, age);
    }

    @Override
    String makeSound() {
        return "Маа!";
    }
}

// Тэмээ класс
class Camel extends Livestock implements WorkRole {
    public Camel(String name, int age) {
        super(name, age);
    }

    @Override
    String makeSound() {
        return "Буйлна!";
    }

    @Override
    public String performTask() {
        return "Тэмээ говийн тээвэрт хэрэглэгдэнэ.";
    }
}

// 4. Сүрэг класс (Herd class)
class Herd {
    ArrayList<Livestock> livestock = new ArrayList<>();

    void addLivestock(Livestock animal) {
        livestock.add(animal);
    }

    void dailyRoutine() {
        for (Livestock animal : livestock) {
            System.out.println(animal.name + ": " + animal.makeSound());
            
            if (animal instanceof WorkRole) {
                System.out.println(((WorkRole) animal).performTask());
            }
        }
    }
}

// Үндсэн класс (Main class)
public class NomadLivestockDemo {
    public static void main(String[] args) {
        Herd herd = new Herd();
        
        herd.addLivestock(new Horse("Шарга", 4));
        herd.addLivestock(new Sheep("Халзан", 2));
        herd.addLivestock(new Camel("Хүрэн", 6));
        
        herd.dailyRoutine();
    }
}