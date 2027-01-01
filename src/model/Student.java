package model;

public class Student {
    private String name;
    private String surname;
    private Integer age;
    private Integer gradYear;
    private Double grade;
    private Integer classNo;
    private String course;
    private String email;

    public Student(String name, String surname, Integer age, Integer gradYear, Double grade, Integer classNo, String course , String email) {
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.gradYear = gradYear;
        this.grade = grade;
        this.classNo = classNo;
        this.course = course;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Integer getGradYear() {
        return gradYear;
    }

    public void setGradYear(Integer gradYear) {
        this.gradYear = gradYear;
    }

    public Double getGrade() {
        return grade;
    }

    public void setGrade(Double grade) {
        this.grade = grade;
    }

    public Integer getClassNo() {
        return classNo;
    }

    public void setClassNo(Integer classNo) {
        this.classNo = classNo;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "========== STUDENT INFO ==========\n" +
                "Name: " + name + "\n" +
                "Surname: " + surname + "\n" +
                "Age: " + age + "\n" +
                "Email: " + email + "\n" +
                "Graduation Year: " + gradYear + "\n" +
                "Grade: " + grade + "\n" +
                "Class No: " + classNo + "\n" +
                "Course: " + course + "\n" +
                "==================================";
    }
}
