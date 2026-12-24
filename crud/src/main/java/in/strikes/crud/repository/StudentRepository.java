package in.strikes.crud.repository;

import in.strikes.crud.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Component
public interface StudentRepository extends JpaRepository<Student,Long> {

 }
