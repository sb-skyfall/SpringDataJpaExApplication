package com.shubham.SpringDataJPAEx;

import com.shubham.SpringDataJPAEx.model.Student;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@SpringBootApplication
public class SpringDataJpaExApplication {

	public static void main(String[] args) {

		ApplicationContext context =SpringApplication.run(SpringDataJpaExApplication.class, args);
		StudentService service=context.getBean(StudentService.class);
		Student s1 = context.getBean(Student.class);
		Student s2 = context.getBean(Student.class);
		Student s3 = context.getBean(Student.class);
		Student s4 = context.getBean(Student.class);

		s1.setRollNo(1);
		s1.setName("Shubham Bhattacharya");
		s1.setMarks(95);

		s2.setRollNo(2);
		s2.setName("Shubham Ghosh");
		s2.setMarks(95);

		s3.setRollNo(3);
		s3.setName("Shubham Das");
		s3.setMarks(90);

		s4.setRollNo(4);
		s4.setName("Shubham Gupta");
		s4.setMarks(85);

		List<Student> students = Stream.of(s1,s2,s3,s4).toList();
		service.addAll(students);

	}

}
