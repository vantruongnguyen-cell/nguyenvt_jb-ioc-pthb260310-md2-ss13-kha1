package baigioi1.model;

import baikha2.business.Manage;

import java.util.ArrayList;

public class InvoiceManager implements Manage<Invoice> {
    private ArrayList<Invoice> invoices = new ArrayList<>();

    // Thêm hóa đơn
    @Override
    public void add(Invoice item) {
        invoices.add(item);
        System.out.println("Hóa đơn đã được thêm thành công.");
    }

    // Sửa hóa đơn
    @Override
    public void update(int id, Invoice item) {

        boolean found = false;

        for (Invoice i : invoices) {

            if (i.getId() == id) {
                i.setAmount(item.getAmount());

                found = true;
                System.out.println("Hóa đơn đã được sửa thành công.");
                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy hóa đơn.");
        }
    }

    // Xóa hóa đơn
    @Override
    public void delete(int id) {

        boolean found = false;

        for (Invoice i : invoices) {

            if (i.getId() == id) {
                invoices.remove(i);

                found = true;
                System.out.println("Đã xóa hóa đơn thành công.");
                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy hóa đơn.");
        }
    }

    // Hiển thị danh sách hóa đơn
    @Override
    public void display() {

        if (invoices.isEmpty()) {
            System.out.println("Danh sách hóa đơn trống.");
            return;
        }

        System.out.println("\nDanh sách hóa đơn:");

        for (Invoice i : invoices) {
            System.out.println(i);
        }
    }
}
