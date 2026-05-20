package baigioi1.presentation;

import baigioi1.model.Invoice;
import baigioi1.model.InvoiceManager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        InvoiceManager manager = new InvoiceManager();

        int choice;

        do {

            System.out.println("\n*************** MENU QUẢN LÝ HÓA ĐƠN ***************");
            System.out.println("1. Thêm hóa đơn");
            System.out.println("2. Sửa hóa đơn");
            System.out.println("3. Xóa hóa đơn");
            System.out.println("4. Hiển thị danh sách hóa đơn");
            System.out.println("5. Thoát");

            System.out.print("Lựa chọn của bạn: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:

                    System.out.print("Nhập mã hóa đơn: ");
                    int id = Integer.parseInt(sc.nextLine());

                    System.out.print("Nhập số tiền: ");
                    double amount = Double.parseDouble(sc.nextLine());

                    Invoice invoice = new Invoice(id, amount);

                    manager.add(invoice);

                    break;

                case 2:

                    manager.display();

                    System.out.print("Nhập mã hóa đơn cần sửa: ");
                    int updateId = Integer.parseInt(sc.nextLine());

                    System.out.print("Nhập số tiền mới: ");
                    double newAmount = Double.parseDouble(sc.nextLine());

                    Invoice newInvoice = new Invoice(updateId, newAmount);

                    manager.update(updateId, newInvoice);

                    break;

                case 3:

                    manager.display();

                    System.out.print("Nhập mã hóa đơn cần xóa: ");
                    int deleteId = Integer.parseInt(sc.nextLine());

                    manager.delete(deleteId);

                    break;

                case 4:

                    manager.display();

                    break;

                case 5:

                    System.out.println("Thoát chương trình.");
                    break;

                default:

                    System.out.println("Lựa chọn không hợp lệ !");
            }

        } while (choice != 5);
    }
}
