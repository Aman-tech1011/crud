package in.strikes.crud.controller;

import in.strikes.crud.entity.Student;
import in.strikes.crud.service.SudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    // read
    @GetMapping("/get/{id}")
    public ResponseEntity<Student> getStudent(@PathVariable Long id){
                Student studentResp=studentSerivce.getStudent(id);
               if(studentResp==null){
                   return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
               }
               return ResponseEntity.ok(studentResp);
    }
    // readAll
    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getStudent(){
        List<Student> studentList=studentSerivce.getAllStudent();
        if(studentList.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(studentList);
    }
    // update
    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id,@RequestBody Student studentReq){
        Student studentResp=studentSerivce.updateStudent(id,studentReq);
        if(studentResp==null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(studentResp);
    }
}
