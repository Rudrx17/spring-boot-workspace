package in.strikes;

import in.strikes.model.Student;
import in.strikes.repository.StudentRepository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        StudentRepository studentRepository = new StudentRepository();
//        studentRepository.createStudent(new Student("Aryan", "aryan@gmail.com", 20));
//        studentRepository.updateStudent(new Student("Rudrax" , "rudraksh@gamil.com" , 20),2L);
//        studentRepository.deleteStudent(4L);
//        studentRepository.getStudentById(3L);
        studentRepository.getStudent();
    }
}
