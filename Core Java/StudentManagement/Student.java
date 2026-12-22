package StudentManagement;
public class Student {
    // 1. Attributes (kept private for encapsulation)
    private int id;
    private String name;
    private int age;
    private String course;

    // 2. Constructor
    public Student(int id, String name, int age, String course) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    // 3. Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    // 4. Override toString()
    @Override
    public String toString() {
        return "Student{id=" + id +
               ", name='" + name + '\'' +
               ", age=" + age +
               ", course='" + course + '\'' +
               '}';
    }
}
