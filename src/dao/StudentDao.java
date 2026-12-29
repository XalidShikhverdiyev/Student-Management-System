package dao;

import model.Student;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class StudentDao {

    private List<Student> students = new ArrayList<>();

    public void addStudentInfo(Student student) {
        students.add(student);
    }

    public List<Student> getAllStudent(){
        return students;
    }

    public List<Student> deleteStudent(){
        return students;
    }


}