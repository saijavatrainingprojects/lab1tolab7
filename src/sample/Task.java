package sample;

import java.util.HashMap;
import java.util.Map;

class Student {
    String name;
    int mark;

    public Student(String name, int mark) {
        this.name = name;
        this.mark = mark;
    }

    // Override hashCode to force a collision
    @Override
    public int hashCode() {
        return 53; 
    }

    // Equals method checks for actual content equality
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Student person = (Student) obj;
        return mark == person.mark && name.equals(person.name);
    }

    @Override
    public String toString() {
        return name + " (" + mark + ")";
    }
}

public class Task {
    public static void main(String[] args) {
        Map<Student, String> map = new HashMap<>();

        Student p1 = new Student("Anu", 30);
        Student p2 = new Student("Lyna", 20); // Different person, but same hash code

        map.put(p1, "Engineer");
        map.put(p2, "Designer");

        System.out.println("Map size: " + map.size());

        for (Map.Entry<Student, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " => " + entry.getValue());
        }

        // Lookup test
        System.out.println("Job of Anu: " + map.get(p1));
        System.out.println("Job of Lyna: " + map.get(p2));
    }
}
