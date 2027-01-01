import model.Student;
import service.StudentService;

import javax.swing.plaf.synth.SynthRadioButtonMenuItemUI;

void main() {
    /*
    1. Add Student
    2. Show All Students
    3. Search Student - by some fields
    4. Delete Student
    5. Update Student
    0. Exit
     */

    StudentService studentService = new StudentService();
    try(Scanner scanner = new Scanner(System.in)) {
        String ch = "";
        while(!ch.equals("0")){
            System.out.println("1. Add Student");
            System.out.println("2. Show All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Update Student");
            System.out.println("0. Exit");
            ch = scanner.next();
            switch (ch){
                case "1":
                    System.out.println("Enter Name");
                    String name = scanner.next();
                    System.out.println("Enter Surname");
                    String surname = scanner.next();
                    System.out.println("Enter Age");
                    Integer age = scanner.nextInt();
                    System.out.println("Enter Grad Year");
                    Integer gradYear = scanner.nextInt();
                    System.out.println("Enter Grade");
                    Double grade = scanner.nextDouble();
                    System.out.println("Enter Class No");
                    Integer classNo = scanner.nextInt();
                    System.out.println("Enter Course");
                    String course = scanner.next();
                    System.out.println("Enter Email");
                    String email = scanner.next();

                    var student = new Student(name , surname , age , gradYear , grade , classNo , course , email);
                    studentService.addStudentInfo(student);

                    break;


                case "2":

                    if (studentService.getAllStudent().isEmpty()) {
                        System.out.println("Student list is empty!");
                    } else {
                        for (Student studentInfo : studentService.getAllStudent()) {
                            System.out.println(studentInfo.toString());
                        }
                    }

                    break;

                case "3":
                    System.out.println("Enter Name");
                    String searchName = scanner.next();
                    System.out.println("Enter Age");
                    Integer searchAge = scanner.nextInt();
                    System.out.println("Enter Course");
                    String searchCourse = scanner.next();
                    System.out.println(studentService.searchStudent(searchName , searchAge , searchCourse));

                    break;

                case "4":
                    System.out.println("Enter Name");
                    String delName = scanner.next();
                    System.out.println("Enter Age");
                    Integer delAge = scanner.nextInt();
                    System.out.println("Enter Course");
                    String delCourse = scanner.next();
                    System.out.println(studentService.deleteStudent(delName , delAge , delCourse));

                    break;

                case "5":
                    System.out.println("Enter Info For Search \n");

                    System.out.println("Enter Name for Search");
                    String searchNameForUpdate = scanner.next();
                    System.out.println("Enter Surname For Search");
                    String searchSurnameForUpdate = scanner.next();
                    System.out.println("Enter Age For Search");
                    Integer searchAgeForUpdate = scanner.nextInt();

                    System.out.println("=== Updated Info === \n");

                    System.out.println("Enter Updated Name");
                    String updateName = scanner.next();
                    System.out.println("Enter Updated Surname");
                    String updateSurname = scanner.next();
                    System.out.println("Enter Updated Age");
                    Integer updateAge = scanner.nextInt();
                    System.out.println("Enter Updated GradYear");
                    Integer updateGradYear = scanner.nextInt();
                    System.out.println("Enter Updated Grade");
                    Double updateGrade = scanner.nextDouble();
                    System.out.println("Enter Updated Class No");
                    Integer updateClassNO = scanner.nextInt();
                    System.out.println("Enter Updated Course");
                    String updateCourse = scanner.next();
                    System.out.println("Enter Updated Email");
                    String updateEmail = scanner.next();
                    Student updatedStudent = studentService.updateStudent(
                            searchNameForUpdate ,
                            searchSurnameForUpdate ,
                            searchAgeForUpdate ,
                            updateName ,
                            updateSurname ,
                            updateAge ,
                            updateGradYear ,
                            updateGrade ,
                            updateClassNO ,
                            updateCourse ,
                            updateEmail
                    );

                    if(updatedStudent != null){
                        System.out.println(updatedStudent);
                    }else{
                        System.out.println("Student not found!");
                    }
                    break;

                case "0":
                    System.out.println("Program terminated!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
                    break;
            }

        }
    }

}
