package baikha2.model;

import baikha2.business.Manage;

import java.util.ArrayList;

public class AttendanceManager implements Manage<Student> {
    private ArrayList<Student> students = new ArrayList<>();

    //Thêm sinh viên
    @Override
    public void add(Student student) {
        students.add(student);
        System.out.println("Sinh viên đã được thêm thành công.");
    }

    //Sửa sinh viên
    @Override
    public void update(int id, Student item) {
        boolean found = false;

        for (Student s : students) {
            if (s.getId() == id) {
                s.setName(item.getName());
                found = true;
                System.out.println("Sinh viên đã được sửa thành công.");
                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy sinh viên.");
        }
    }
    // Xóa sinh viên
    @Override
    public void delete(int id) {
        boolean found = false;

        for (Student s : students) {
            if (s.getId() == id) {
                students.remove(s);
                found = true;
                System.out.println("Đã xóa thành công sinh viên !");
                break;
            }
        }

        if (!found) {
            System.out.println("Không tìm thấy sinh viên.");
        }
    }
    // Hiển thị danh sách
    @Override
    public void display() {
        if (students.isEmpty()) {
            System.out.println("Danh sách sinh viên trống.");
            return;
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }
}

