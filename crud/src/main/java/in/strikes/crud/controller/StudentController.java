package in.strikes.crud.controller;

import in.strikes.crud.entity.Student;
import in.strikes.crud.service.SudentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private SudentService studentSerivce;

    StudentController(SudentService studentSerivce){
        this.studentSerivce=studentSerivce;
    }
    // create
    @PostMapping
    public Student createStudent(@RequestBody Student student){
        Student createdStudent=studentSerivce.createStudent(student);
        return createdStudent;
    }
}
