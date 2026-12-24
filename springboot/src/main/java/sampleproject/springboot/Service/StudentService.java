package sampleproject.springboot.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sampleproject.springboot.Dto.Studentdto;
import sampleproject.springboot.Entity.StudentEntity;
import sampleproject.springboot.Repository.studentRepository;

@Service
public class StudentService {
    @Autowired
    studentRepository studentRepository;

    public String Studentlogic(Studentdto studentdto){
        StudentEntity details=new StudentEntity();
        studentRepository.save(details);
        return "Student detailed added";
    }


}
