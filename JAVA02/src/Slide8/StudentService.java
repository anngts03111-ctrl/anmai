/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Slide8;

import java.util.ArrayList;
import java.util.List;

// Lớp xử lý nghiệp vụ
public class StudentService {

    // Danh sách sinh viên
    private List<Student> list = new ArrayList<>();

    // Thêm sinh viên
    public void add(Student s) {
        list.add(s);
    }

    // Hiển thị danh sách
    public void display() {
        if (list.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }

        for (Student s : list) {
            System.out.println(s.name() + " - " + s.age());
        }
    }
}