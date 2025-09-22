package com.example.student_management_app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class StudentController {

    @Autowired
    StudentService studentService;

    @GetMapping("/get-student")    //https://studentData.com/get-student?regNo = any register no that we want
    public Student getStudent(@RequestParam("regNo") int regNo)
    {
        return studentService.getStudent(regNo);
    }


    @GetMapping("/get-student-by-pathVariable/{regNo}")     //hhtps://studentData.com/get-student-by-pathVariable/any registrion no that we want
    public Student getStudentByPathVariable(@PathVariable("regNo") int regNo)
    {
        return studentService.getStudentByPathVariable(regNo);
    }


    @PostMapping("/add-student")
    public String addStudent(@RequestBody Student student)
    {
        return studentService.addStudent(student);
    }


    @PostMapping("/add-teacher")
    public ResponseEntity<String> addTeacher(@RequestBody Teacher teacher)
    {
        studentService.addTeacher(teacher);
        return new ResponseEntity<>("Mam you are memeber of school now !!", HttpStatus.CREATED);
    }


    @GetMapping("/getTeacherByName")
    public ResponseEntity<Teacher>getTeacherByName(@RequestParam("name") String name)
    {
        Teacher teacher = studentService.getTeacherByName(name);

        if(teacher == null)
        {
            return new ResponseEntity<>(teacher,HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(teacher,HttpStatus.FOUND);
    }



    @GetMapping("/getStudentsName")
    // get all student name who taught by provided teacher id;
    public ResponseEntity<List<String>> getStudentName()
    {
        List<String> students = studentService.getStudentName();
        return new ResponseEntity<List<String>>(students,HttpStatus.FOUND);
    }







    //delete teacher by using their name
    @PostMapping("/deleteTeacher/{name}")
    public ResponseEntity<String> deleteTeacher(@PathVariable("name") String name)
    {
        String temp = studentService.deleteTeacher(name);

        if(temp == null)
        {
            return new ResponseEntity<>("Teacher Not Available",HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(temp,HttpStatus.FOUND);
    }











}
