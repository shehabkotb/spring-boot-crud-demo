package com.example.studentmanagement.controller;

import com.example.studentmanagement.model.EnrollmentExpansion;
import org.springframework.core.convert.converter.Converter;
import org.springframework.stereotype.Component;

@Component
public class EnrollmentExpansionConverter implements Converter<String, EnrollmentExpansion> {

    @Override
    public EnrollmentExpansion convert(String source) {
        return EnrollmentExpansion.fromValue(source);
    }
}
