package ra.presentation;
import ra.business.StudentBusiness;
import ra.entity.Student;
import java.util.Scanner;

public class StudentManagement {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentBusiness business = StudentBusiness.getInstance();

        while (true) {
            try {
                System.out.println("\n*************** QUAN LY SINH VIEN ***************");
                System.out.println("1. Hien thi danh sach sinh vien");
                System.out.println("2. Them moi sinh vien");
                System.out.println("3. Cap nhat thong tin sinh vien theo ma sinh vien");
                System.out.println("4. Xoa sinh vien theo ma sinh vien");
                System.out.println("5. Tim kiem sinh vien theo ten");
                System.out.println("6. Loc danh sach sinh vien gioi");
                System.out.println("7. Sap xep danh sach sinh vien giam dan theo diem");
                System.out.println("8. Thoat chuong trinh");
                System.out.println("***************************************************\n");
                System.out.println("Lua chon cua ban: ");

                int choice = Integer.parseInt(scanner.nextLine());
                switch (choice) {
                    case 1 -> business.displayAll();

                    case 2 -> {
                        boolean continueAdd = true;
                        while (continueAdd) {
                            Student s = new Student();
                            System.out.println("Nhap ma sinh vien moi (VD: SV001):  ");

                            s.setStudentId(scanner.nextLine());

                            s.inputData(scanner);

                            business.addStudent(s);

                            System.out.println("Tiep tuc them sinh vien? (Y/N): ");
                            if (scanner.nextLine().equalsIgnoreCase("N")) continueAdd = false;
                        }
                    }

                    case 3 -> business.updateStudent(scanner);

                    case 4 -> business.deleteStudent(scanner);

                    case 5 -> business.searchByName(scanner);

                    case 6 -> business.filterScholarShip();

                    case 7 -> business.sortByGPA();

                    case 8 -> {
                        System.out.println("Thoat chuong trinh...");
                        System.exit(0);
                    }
                    default -> System.err.println("Vui long nhap lua chon tu 1-8!");
                }
            } catch (Exception e) {
                System.err.println("Da co loi xay ra hoac nhap sai dinh dang, vui long nhap lai!");
            }
        }
    }
}
