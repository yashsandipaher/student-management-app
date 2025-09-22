package com.example.student_management_app;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class StudentRepository {


    Map<Integer,Student> studentDB = new HashMap<>();
    Map<Integer,Teacher> teacherDB = new HashMap<>();

    Map<Integer, List<Integer>> teacherStudentDB = new HashMap<>();




    public Student getStudent(int regNo)
    {
        return studentDB.get(regNo);
    }

    public Student getStudentByPathVariable(int regNo)
    {
        return studentDB.get(regNo);
    }


    public void addStudent(Student student)
    {
        studentDB.put(student.getRegNo(),student);
    }


    public Teacher addTeacher(Teacher teacher)
    {
        return teacherDB.put(teacher.getTeacherId(),teacher);
    }


    public Teacher getTeacherByName(String name)
    {
        for(Integer teacherId : teacherDB.keySet())
        {
            if(teacherDB.get(teacherId).getName().equals(name))
            {
                return teacherDB.get(teacherId);
            }
        }
        return null;
    }



    // get all student name who taught by provided teacher id;
    public List<String> getStudentName()
    {
        List<String> ans = new ArrayList<>();

       for(Integer ids : studentDB.keySet())
       {
           ans.add(studentDB.get(ids).getName());
       }
        return ans;
    }


    public String deleteTeacher(String name) {


        for(Integer id : teacherDB.keySet())
        {
            if(teacherDB.get(id).getName().equals(name))
            {
                teacherDB.remove(id);
                return name = " with teacher ID "+ id +" deleted successfully !!";
            }
        }

        return null;

    }
}
