package com.Students.Systems_Students.controllers;

import com.Students.Systems_Students.domain.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/alumnos")
public class StudentsController {
    //Vamos a simular una Base de Datos con una Lista
    private List<Student> students = new ArrayList<>(Arrays.asList(
            new Student(1, "Laura Fernandez", "LauraF@mail.com", 21, "Análisis Matemático"),
            new Student(2, "Carlos Fernandez", "CarlosF@mail.com", 22, "Programación"),
            new Student(3, "Ana Martinez", "AnaM@mail.com", 23, "Administración de Redes"),
            new Student(4, "Miguel López", "MigueL@mail.com", 24, "Matemáticas Discreta")

    ));

    //Mostrar todos los alumnos
    @GetMapping
    public List<Student> getStudents() {
        return students;
    }

    //Consultar un alumno por email
    @GetMapping("/{email}")
    public Student getStudent(@PathVariable String email) {
        for (Student s : students) {
            if (s.getEmail().equalsIgnoreCase(email)) {
                return s;
            }
        }
        return null;

    }

    //Crear un alumno
    @PostMapping
    public Student postStudent(@RequestBody Student student) {
        students.add(student);
        return student;
    }

    //Modificación total de un Alumno
    @PutMapping
    public Student putStudent(@RequestBody Student student) {
        for (Student s : students) {
            if (s.getId() == student.getId()) {
                s.setName(student.getName());
                s.setEmail(student.getEmail());
                s.setAge(student.getAge());
                s.setCourse(student.getCourse());
                return s;
            }
        }
        return null;
    }

    //Modificación Parcial de un Alumno
    @PatchMapping
    public Student pachStudent( @RequestBody Student student) {
        for (Student s : students) {
           if(s.getId()==student.getId()){
               if (student.getName() != null) {
                   s.setName(student.getName());
               }
               if (student.getEmail() != null) {
                   s.setEmail(student.getEmail());
               }
               if (student.getAge() != 0) {
                   s.setAge(student.getAge());
               }
               if (student.getCourse() != null) {
                   s.setCourse(student.getCourse());
               }
               return s;
           }
        }
        return null;
    }

    //Eliminar un alumno
    @DeleteMapping("/{id}")
    public Student deleteStudnt(@PathVariable int id){
        for(Student s : students){
            if(s.getId()==id){
             students.remove(s);
             return s;
            }
        }
        return null;
    }

}



