package com.shubham.SpringDataJPAEx.aspect;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.FIELD)
@Retention(RetentionPolicy.RUNTIME)
//@Constraint(validatedBy = CodingShuttleEmailValidator)
public @interface CodingShuttleEmail {

    public String[] allowedDomains() default {};
    String message() default "Please provide a valid cShuttle Email";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
