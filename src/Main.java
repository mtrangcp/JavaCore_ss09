import gioi1.Manager;
import kha1.Student;
import kha2.Animal;
import kha2.Cat;
import kha2.Dog;
import xs1.Employee;
import xs1.OfficeEmployee;
import xs1.ProductionEmployee;
import xs2.Circle;
import xs2.Rectangle;
import xs2.Shape;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // kha 1
//        Student student = new Student("Nguyen vann a", 19, "SV001", 3.4F);
//        student.display();

        // kha 2
//        Cat cat = new Cat();
//        cat.makeSound();
//        Dog dog = new Dog();
//        dog.makeSound();

        // gioi 1
//        Manager manager = new Manager("Nguyen van a", 20000, "Sale");
//        manager.display();

        // gioi 2
//        Animal animal = new Dog();
//        animal.makeSound();
//        if (animal instanceof Dog) {
//            Dog newDog = (Dog) animal;
//            newDog.bark();
//        }

        // xs 1
//        List<Employee> list = new ArrayList<>();
//
//        list.add(new OfficeEmployee("Nguyen Van A", 10_000_000));
//        list.add(new ProductionEmployee("Tran Thi B", 300, 20_000));
//        list.add(new ProductionEmployee("Le Van C", 150, 30_000));
//
//        double totalSalary = 0;
//
//        System.out.println("Danh sách lương nhân viên:");
//
//        int i = 1;
//        for (Employee e : list) {
//            double salary = e.calculateSalary();
//            totalSalary += salary;
//
//            if (e instanceof OfficeEmployee) {
//                System.out.printf(
//                        "%d. %s (Office) - Lương: %,.0f%n",
//                        i++, e.getName(), salary
//                );
//            } else if (e instanceof ProductionEmployee p) {
//                System.out.printf(
//                        "%d. %s (Production) - Lương: %,.0f (%d sản phẩm * %,.0f)%n",
//                        i++, e.getName(), salary,
//                        p.getNumOfProducts(), p.getPrice()
//                );
//            }
//        }

//        System.out.printf("%n=> TỔNG LƯƠNG CÔNG TY: %,.0f%n", totalSalary);

        // xs 2
        List<Shape> list1 = new ArrayList<>();

        list1.add(new Circle(5));
        list1.add(new Rectangle(3, 4));
        list1.add(new Rectangle(6));

        double totalArea = 0;
        int i = 1;

        System.out.println("Kết quả tính toán hình học:\n");

        for (Shape s : list1) {
            double area = s.calculateArea();
            totalArea += area;

            if (s instanceof Circle c) {
                System.out.printf(
                        "%d. Hình tròn (r=%.1f) - Diện tích: %.2f%n%n",
                        i++, c.getRadius(), area
                );
            }
            else if (s instanceof Rectangle r) {
                if (r.isSquare()) {
                    System.out.printf(
                            "%d. Hình vuông (cạnh %.1f) - Diện tích: %.2f%n%n",
                            i++, r.getWidth(), area
                    );
                } else {
                    System.out.printf(
                            "%d. Hình chữ nhật (%.1f x %.1f) - Diện tích: %.2f%n%n",
                            i++, r.getWidth(), r.getHeight(), area
                    );
                }
            }
        }

        System.out.printf("=> Tổng diện tích các hình: %.2f%n", totalArea);

    }
}