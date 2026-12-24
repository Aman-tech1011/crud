package in.strikes.crud.service;


import in.strikes.crud.entity.Student;
import in.strikes.crud.repository.StudentRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class SudentService {
    private StudentRepository studentRepository;

    SudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }
    public Student createStudent(Student studentReq){
        // business logic
        Student studentResp=studentRepository.save(studentReq);
        return studentResp;
    }
}
