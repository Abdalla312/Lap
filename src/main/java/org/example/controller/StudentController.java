package org.example.controller;

import org.example.Serv.StudentService;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;


@Controller("StudentController")
public class StudentController implements BeanNameAware {
    final private StudentService studentService;
    private String beanName;

    public StudentController(StudentService studentService) {
        System.out.println("StudentController");
        this.studentService = studentService;
    }

    static public String getBeanId() {
        return "StudentController";
    }

    public void init() {
        System.out.println("Step 5: Bean Initialized" + " - Bean Name: " + beanName);
    }

    public void destroy() {
        System.out.println("Step 7: Bean Destroyed" + " - Bean Name: " + beanName);
    }

    @Override
    public void setBeanName(String name) {
        this.beanName = name;
    }


}
