package com.shubham.SpringDataJPAEx;

import com.shubham.SpringDataJPAEx.aspect.CodingShuttleEmail;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;
import java.util.List;

public class CodingShuttleEmailValidator implements ConstraintValidator<CodingShuttleEmail,String> {

    private List<String> allowedDomains = List.of();

    @Override
    public void initialize(CodingShuttleEmail constraintAnnotation) {
        allowedDomains = Arrays.stream(constraintAnnotation.allowedDomains()).toList();
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context){
        String domain = value.substring(value.lastIndexOf("@")+1);
        return allowedDomains.contains(domain);
    }
}



