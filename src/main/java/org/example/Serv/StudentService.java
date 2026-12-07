package org.example.Serv;

import org.example.Repo.StudentRepository;
import org.example.Student;
import org.springframework.beans.factory.annotation.Autowired;

public class StudentService {

    private StudentRepository studentRepository;


    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
        System.out.println("Constructor called");
    }




    static public String getBeanId() {
        return "StudentService";
    }

}
