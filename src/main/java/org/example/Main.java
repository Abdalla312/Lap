package org.example;


import org.example.Repo.StudentRepository;
import org.example.Serv.StudentService;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main(String[] args) throws Exception {
//        // Create a StudentRepository instance
//        StudentRepository studentRepositoryPre = new StudentRepository();
//
//        // Create a StudentService instance and inject the StudentRepository
//        StudentService studentServicePre = new StudentService(studentRepositoryPre);
//
//        // Create a StudentController instance and inject the StudentService
//        StudentController studentControllerPre = new StudentController(studentServicePre);

//        var context = new GenericApplicationContext();
//        context.registerBean("controller" , StudentController.class);
//        context.registerBean("Service" , StudentService.class );
//        context.registerBean("Repository" , StudentRepository.class);
//        context.refresh();


        var context = new ClassPathXmlApplicationContext("applicationContext.xml");
        StudentRepository studentRepository = (StudentRepository) context.getBean("repository");
        StudentService studentService = context.getBean(StudentService.class);
        System.out.println(Arrays.toString(context.getBeanDefinitionNames()));

    }
}
