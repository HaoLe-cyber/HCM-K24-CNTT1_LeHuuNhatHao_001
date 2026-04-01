package ra.entity;
import java.util.Scanner;

public class Student {
    private String studentId;
    private String studentName;
    private int age;
    private double gpa;

    public Student(){
    }

    public Student(String studentId, String studentName, int age, double gpa) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.age = age;
        this.gpa = gpa;
    }

    public String getStudentId() {
        return studentId;
    }
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    public String getStudentName() {
        return studentName;
    }
    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public double getGpa() {
        return gpa;
    }
    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    public void inputData(Scanner scanner){
        System.out.println("Nhap ten sinh vien: ");
        this.studentName = scanner.nextLine();

        while(true) {
            try{
                System.out.println("Nhap tuoi sinh vien (>18): ");
                this.age = Integer.parseInt(scanner.nextLine());
                if(this.age >= 18) break;

                System.err.println("Tuoi sinh vien phai tu 18 tro len!");
            } catch(NumberFormatException e){
                System.err.println("Vui long nhap so nguyen!");
            }
        }
        while (true){
            try {
                System.out.println("Nhap GPA (0-10): ");
                this.gpa = Double.parseDouble(scanner.nextLine());
                if (this.gpa >= 0 && this.gpa <= 10) break;

                System.err.println("GPA phai nam trong khoang 0-10");
            } catch(NumberFormatException e){
                System.err.println("Vui long nhap so thuc!");
            }
        }
    }

    public void displayData(){
        System.out.printf("| ID: %-5s | Ten: %-20s | Tuoi: %-3d | GPA: %-4.2f |\n", studentId, studentName, age, gpa);
    }
}
