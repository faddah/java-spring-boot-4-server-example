package org.faddah.faddahdemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(path = "api/v{version}/students", version = "1")
public class StudentController1 {

    @GetMapping
    public List<Student> getAllStudents() {
        return List.of(
            new Student(
                1,
                "Schlomo",
                28
            ),
            new Student(
                2,
                "Yr MOM!",
                94
            )
        );
    }
}
