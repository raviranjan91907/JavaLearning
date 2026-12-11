
package org.example.firstspringbootrest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentRepository repo;

    @GetMapping("/student")
    public List<StudentInfo> getStudent() {
        List<StudentInfo> students=(List<StudentInfo>)repo.findAll();
        return students;
    }
}
