package cesde;

import java.util.List;

public class Student {

    int id;
    String name;
    String email;
    Course course;
    boolean status;

    public void createStudent(Student student){
        System.out.println("Student created");
    }

    public Student getStudentById(int id){
        return null;
    }

    public List<Student> getAllStudents(){
        return null;
    }

    public Student updateStudent(Student student){
        return student;
    }

    public void deleteStudent(int id){
        System.out.println("Student deleted");
    }
}