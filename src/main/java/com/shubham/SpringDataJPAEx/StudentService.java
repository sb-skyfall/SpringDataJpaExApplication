package com.shubham.SpringDataJPAEx;

import com.shubham.SpringDataJPAEx.model.Student;
import com.shubham.SpringDataJPAEx.repo.StudentRepo;
import jakarta.transaction.Transactional;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Getter
@Setter
public class StudentService {

    @Autowired
    private StudentRepo studentRepo;

    @Transactional
    @LogExecutionTime
    public void addAll(List<Student> students) {
        studentRepo.saveAll(students);
    }
}
