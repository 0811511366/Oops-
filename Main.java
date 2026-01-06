import java.util.Scanner;

class Employee{
    int id;
    String name;
    double salary;

    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public void display() {
        System.out.println("ID: "+id);
        System.out.println("Name: "+name);
        System.out.println("Salary: "+salary);
    }

}

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name: ");
        String name = sc.nextLine();

        System.out.println("Enter your id: ");
        int id = sc.nextInt();

        System.out.println("Enter your salary: ");
        double salary = sc.nextDouble();

        Employee emp=new Employee(id, name, salary);
        emp.display();

        
    }
}