package baikha1.presentation;

import baikha1.model.Person;

import java.util.LinkedList;
import java.util.Scanner;

public class Main {

    public static LinkedList<Person> list = new LinkedList<>();
    static Scanner sc = new Scanner(System.in);

    public static String nhapKhongRong(String message) {
        String input;

        do {
            System.out.print(message);
            input = sc.nextLine().trim();

            if (input.isEmpty()) {
                System.out.println("Vui lòng ko để trống !");
            }

        } while (input.isEmpty());

        return input;
    }

    // Thêm người dùng
    public static void themNguoiDung() {
        String name = nhapKhongRong("Nhập tên người dùng: ");
        String email = nhapKhongRong("Nhập email người dùng: ");
        String phone = nhapKhongRong("Nhập số điện thoại người dùng: ");

        Person p = new Person(name, email, phone);
        list.add(p);

        System.out.println("Người dùng đã được thêm thành công.");
    }

    // Xóa người dùng theo email
    public static void xoaNguoiDung() {
        String email = nhapKhongRong("Nhập email người dùng để xóa: ");

        boolean found = false;

        for (Person p : list) {
            if (p.getEmail().equalsIgnoreCase(email)) {
                list.remove(p);
                found = true;
                System.out.println("Người dùng đã được xóa thành công.");
                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy người dùng.");
        }
    }

    // Hiển thị danh sách
    public static void hienThiDanhSach() {
        if (list.isEmpty()) {
            System.out.println("Danh sách người dùng trống.");
            return;
        }

        System.out.println("\nDanh sách người dùng:");

        for (Person p : list) {
            System.out.println(p);
        }
    }

    public static void menu() {
        int choice;

        do {
            System.out.println("\n*************** MENU QUẢN LÝ NGƯỜI DÙNG ***************");
            System.out.println("1. Thêm người dùng");
            System.out.println("2. Xóa người dùng");
            System.out.println("3. Hiển thị danh sách người dùng");
            System.out.println("4. Thoát");

            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    themNguoiDung();
                    break;

                case 2:
                    xoaNguoiDung();
                    break;

                case 3:
                    hienThiDanhSach();
                    break;

                case 4:
                    System.out.println("Thoát chương trình.");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }

        } while (choice != 4);
    }
    public static void main(String[] args) {
        menu();
    }

}
