package com.example.student_management_app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    StudentRepository studentRepository;

    public Student getStudent(int regNo)
    {
        return studentRepository.getStudent(regNo);
    }


    public Student getStudentByPathVariable(int regNo)
    {
        return studentRepository.getStudent(regNo);
    }

    public String addStudent(Student student)
    {
        studentRepository.addStudent(student);
        return "Hooray!!!!!! Student Data added successfully";
    }



    public Teacher addTeacher(Teacher teacher)
    {
       return studentRepository.addTeacher(teacher);
    }


    public Teacher getTeacherByName(String name) {

        return studentRepository.getTeacherByName(name);

    }




    // get all student name who taught by provided teacher id;
    public List<String> getStudentName()
    {
        return studentRepository.getStudentName();
    }


    //delete teacher by using their name
    public String deleteTeacher(String name) {

        return studentRepository.deleteTeacher(name);

    }
}
