package com.app.librarymanagement.Service.Implementation;

import com.app.librarymanagement.Enums.Status;
import com.app.librarymanagement.Repository.StudentRepository;
import com.app.librarymanagement.Service.StudentService;
import com.app.librarymanagement.model.Card;
import com.app.librarymanagement.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public String addStudent(Student studentData) {

        Student student = new Student();
        student.setName(studentData.getName());
        student.setAge(studentData.getAge());
        student.setDept(studentData.getDept());
        student.setMobNo(studentData.getMobNo());

        Card card = new Card();
        card.setCardStatus(Status.ACTIVATED);

        LocalDate localDate = LocalDate.now().plusYears(1);
        Date expiryDate = Date.from(
                localDate.atStartOfDay(ZoneId.systemDefault()).toInstant()
        );

        card.setExpiryDate(expiryDate);
        card.setStudent(student);
        student.setCard(card);

        studentRepository.save(student);

        return "Student added successfully";
    }

    @Override
    public Student findStudent(int id) {
        return studentRepository.findById(id).orElse(null);
    }

    @Override
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public Student updateMobile(String mobile, int id) {
        Student student = findStudent(id);
        if (student != null) {
            student.setMobNo(mobile);
            return studentRepository.save(student);
        }
        return null;
    }
}
