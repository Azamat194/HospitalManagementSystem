public class Person {
    protected int id;
    private static int idGenerator = 1;
    private String name = "Unknown";
    private int age;

    public Person() {
        id = idGenerator++;
    }

    public Person(String name, int age) {
        this();
        setName(name);
        setAge(age);
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name.strip();
        }
    }

    public void setAge(int age) {
        if (age >= 0 && age <= 120) {
            this.age = age;
        }
    }

    public void displayInfo() {
        System.out.println(this);
    }

    @Override
    public String toString() {
        return "#" + id + " " + name + ", age " + age;
    }
}
