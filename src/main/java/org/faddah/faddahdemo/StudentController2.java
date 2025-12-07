package org.faddah.faddahdemo;

import org.faddah.faddahdemo.Student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "api/v{version}/students", version = "2")
public class StudentController2 {

    @GetMapping
    public List<Student> getAllStudents(@PathVariable String version) {
        return List.of(
                new Student(
                        1,
                        "Lars",
                        42
                ),
                new Student(
                        2,
                        "Puddin\' \'N\' Tame!",
                        34
                )
        );
    }
}