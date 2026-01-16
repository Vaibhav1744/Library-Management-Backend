package com.app.librarymanagement.Service;

import com.app.librarymanagement.model.Student;
import java.util.List;

public interface StudentService {

    String addStudent(Student student);

    Student findStudent(int id);

    List<Student> findAll();

    Student updateMobile(String mobile, int id);
}
