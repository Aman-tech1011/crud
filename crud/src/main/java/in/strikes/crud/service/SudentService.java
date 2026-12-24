
package in.strikes.crud.service;

import in.strikes.crud.entity.Student;
import in.strikes.crud.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SudentService {

    private final StudentRepository studentRepository;

    // Constructor Injection
    public SudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    // create
    public Student createStudent(Student studentReq) {

        Student studentResp = studentRepository.save(studentReq);

        return studentResp;
    }
// get by Id
    public Student getStudent(Long id) {

        Optional<Student> studentResp =
                studentRepository.findById(id);

        if(studentResp.isPresent()){
            return studentResp.get();
        }
        return null;
    }
    // get All Student
    public List<Student> getAllStudent(){
        List<Student> studentList=studentRepository.findAll();
        return studentList;
    }
}
