package ra.business;
import ra.entity.Student;
import java.util.*;
import java.util.stream.Collectors;

public class StudentBusiness {
    private static StudentBusiness instance;

    private List<Student> studentList;

    private StudentBusiness() {
        studentList = new ArrayList<>();
    }

    public static StudentBusiness getInstance() {
        if (instance == null) {
            instance = new StudentBusiness();
        }
        return instance;
    }

    public void displayAll() {
        if (studentList.isEmpty()) {
            System.err.println("Danh sach sinh vien trong!");
            return;
        }
        System.out.println("====================== DANH SACH SINH VIEN ======================");
        studentList.forEach(Student::displayData);
        System.out.println("=================================================================");
    }

    public void addStudent(Student student) {
        Optional<Student> duplicate = studentList.stream().filter(s -> s.getStudentId().equals(student.getStudentId())).findFirst();
        if (duplicate.isPresent()) {
            System.err.println("Ma sinh vien da ton tai!");
        } else {
            studentList.add(student);

            System.out.println("Them moi sinh vien thanh cong!");
        }
    }

    public void updateStudent(Scanner scanner) {
        System.out.println("Nhap ma sinh vien can cap nhat: ");
        String id = scanner.nextLine();
        Optional<Student> studentOpt = studentList.stream().filter(s -> s.getStudentId().equals(id)).findFirst();
        if (studentOpt.isPresent()) {
            Student s =  studentOpt.get();
            System.out.println("1. Cap nhat ten | 2. Cap nhat tuoi | 3. Cap nhat GPA | 4. Cap nhat tat ca");
            int choice = Integer.parseInt(scanner.nextLine());
            switch (choice) {
                case 1 -> {
                    System.out.println("Ten moi: ");
                    s.setStudentName(scanner.nextLine());
                }
                case 2 -> {
                    System.out.println("Tuoi moi: ");
                    s.setAge(Integer.parseInt(scanner.nextLine()));
                }
                case 3 -> {
                    System.out.println("GPA moi: ");
                    s.setGpa(Double.parseDouble(scanner.nextLine()));
                }
                case 4 -> s.inputData(scanner);
            }
            System.out.println("Cap nhat thanh cong!");
        } else {
            System.err.println("Ma sinh vien khong ton tai!");
        }
    }

    public void deleteStudent(Scanner scanner) {
        System.out.println("Nhap ma sinh vien can xoa: ");
        String id = scanner.nextLine();
        boolean removed = studentList.removeIf(s -> s.getStudentId().equals(id));
        if (removed) {
            System.out.println("Xoa sinh vien thanh cong!");
        } else {
            System.err.println("Ma sinh vien khong ton tai!");
        }
    }

    public void searchByName(Scanner scanner) {
        System.out.println("Nhap ten sinh vien can tim: ");
        String keyword = scanner.nextLine().toLowerCase();
        List<Student> results = studentList.stream().filter(s -> s.getStudentName().toLowerCase().contains(keyword)).collect(Collectors.toList());
        if (results.isEmpty()) {
            System.err.println("Khong tim thay sinh vien nao!");
        } else {
            results.forEach(Student::displayData);
            System.out.println("Tong so sinh vien tim thay: " + results.size());
        }
    }

    public void filterScholarShip() {
        List<Student> results = studentList.stream().filter(s -> s.getGpa() >= 8.0).collect(Collectors.toList());
        if (results.isEmpty()) {
            System.err.println("Khong co sinh vien nao du dieu kien hoc bong (GPA >= 8.0)!");
        } else {
            results.forEach(Student::displayData);
        }
    }

    public void sortByGPA() {
        studentList.stream().sorted(Comparator.comparing(Student::getGpa).reversed()).forEach(Student::displayData);
    }
}
