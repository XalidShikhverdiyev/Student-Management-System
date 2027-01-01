package service;

import dao.StudentDao;
import model.Student;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;


public class StudentService {
    StudentDao studentDao = new StudentDao();
    public void addStudentInfo(Student student) {
        studentDao.addStudentInfo(student);
    }

    public List<Student> getAllStudent(){
        return studentDao.getAllStudent();
    }

    public boolean deleteStudent(String name, Integer age, String course) {
        var st = getAllStudent();
        Iterator<Student> iterator = st.iterator();

        while (iterator.hasNext()) {
            Student student = iterator.next();
            if (student.getName().equalsIgnoreCase(name) && student.getAge().equals(age) && student.getCourse().equalsIgnoreCase(course)) {
                iterator.remove();
                return true;
            }
        }

        return false;
    }

    public List<Student> searchStudent(String name , Integer age , String course){
        var st = getAllStudent();
        List<Student> newList = new ArrayList<>();
        for(Student student : st){
            if(student.getName().equalsIgnoreCase(name) && student.getAge().equals(age) && student.getCourse().equalsIgnoreCase(course)){
                newList.add(student);
            }
        }

        return newList;
    }

    public Student updateStudent(String oldName , String oldSurname , Integer oldAge , String name , String surname ,Integer age ,  Integer gradYear , Double grade , Integer classNo , String course , String email) {

        var st = getAllStudent();
        Iterator<Student> iterator = st.iterator();

        while (iterator.hasNext()) {

            Student student = iterator.next();

            if (student.getName().equalsIgnoreCase(oldName) && student.getSurname().equalsIgnoreCase(oldSurname) && student.getAge().equals(oldAge)) {

                student.setName(name);
                student.setSurname(surname);
                student.setAge(age);
                student.setGradYear(gradYear);
                student.setGrade(grade);
                student.setClassNo(classNo);
                student.setCourse(course);
                student.setEmail(email);

                return student;
            }
        }

        return null;
    }
}
