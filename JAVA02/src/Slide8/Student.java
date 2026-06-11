/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Slide8;
public record Student(String name, int age) {

    public Student {
        if (age < 0) {
            throw new IllegalArgumentException("Tuổi phải >= 0");
        }
    }
}
