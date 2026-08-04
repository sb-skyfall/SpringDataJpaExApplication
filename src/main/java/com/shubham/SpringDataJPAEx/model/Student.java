package com.shubham.SpringDataJPAEx.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope(value = "prototype")
@Getter
@Setter
@ToString
@Entity
public class Student {

    @Id
    private int rollNo;
    private String name;
    private int marks;

    private String workEmail;

}
