package kha1;

public class Person {
    private String fullname;
    private int age;

    public Person(String fullname, int age) {
        this.fullname = fullname;
        this.age = age;
    }

    public void display() {
        System.out.printf("\nFullname: %s - Age: %d", fullname, age);
    }
}
