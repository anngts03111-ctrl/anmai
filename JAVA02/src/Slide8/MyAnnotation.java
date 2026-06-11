/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Slide8;
// Record dùng để chứa dữ liệu
public @interface MyAnnotation {
}
public record Student(String name, int age) {

    // Constructor kiểm tra dữ liệu
    public Student {
        if (age < 0) {
            throw new IllegalArgumentException("Tuổi phải >= 0");
        }
    }

    public static void main(String[] args) {
        Student s1 = new Student("An", 20);
        System.out.println(s1);

        Student s2 = new Student("Bình", -1);
        System.out.println(s2);
    }
}