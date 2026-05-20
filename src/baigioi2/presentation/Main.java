package baigioi2.presentation;

import baigioi2.model.Order;
import baigioi2.model.OrderManager;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OrderManager manager = new OrderManager();

        int choice;

        do {
            System.out.println("\n*************** MENU QUẢN LÝ ĐƠN HÀNG ***************");
            System.out.println("1. Thêm đơn hàng");
            System.out.println("2. Sửa đơn hàng");
            System.out.println("3. Xóa đơn hàng");
            System.out.println("4. Hiển thị danh sách đơn hàng");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Nhập mã đơn hàng: ");
                    String id = sc.nextLine();

                    while (id.trim().isEmpty()) {
                        System.out.println("Vui lòng không để trống!");
                        System.out.print("Nhập mã đơn hàng: ");
                        id = sc.nextLine();
                    }

                    System.out.print("Nhập tên khách hàng: ");
                    String name = sc.nextLine();

                    manager.add(new Order(id, name));
                    break;

                case 2:
                    manager.display();

                    System.out.print("Nhập mã đơn hàng cần sửa: ");
                    String updateId = sc.nextLine();

                    int updateIndex = manager.findById(updateId);

                    if (updateIndex != -1) {
                        System.out.print("Nhập tên khách hàng mới: ");
                        String newName = sc.nextLine();

                        manager.update(updateIndex,
                                new Order(updateId, newName));
                    } else {
                        System.out.println("Không tìm thấy đơn hàng.");
                    }
                    break;

                case 3:
                    manager.display();

                    System.out.print("Nhập mã đơn hàng cần xóa: ");
                    String deleteId = sc.nextLine();

                    int deleteIndex = manager.findById(deleteId);

                    if (deleteIndex != -1) {
                        manager.delete(deleteIndex);
                    } else {
                        System.out.println("Không tìm thấy đơn hàng.");
                    }
                    break;

                case 4:
                    manager.display();
                    break;

                case 5:
                    System.out.println("Thoát chương trình.");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }

        } while (choice != 5);
    }
}
