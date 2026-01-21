package edu.birzeit.experiment8;

public class Student {
    private int ID;
    private String name;
    private Double age;

    public Student() {}

    public Student(int ID, String name, Double age) {
        this.ID = ID;
        this.name = name;
        this.age = age;
    }

    // Getters and Setters
    public int getID() { return ID; }
    public void setID(int ID) { this.ID = ID; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getAge() { return age; }
    public void setAge(Double age) { this.age = age; }

    @Override
    public String toString() {
        return "Student{\n" +
                "ID=" + ID + "\n" +
                "name='" + name + '\'' + "\n" +
                "age=" + age + "\n" +
                '}';
    }
}