package sampleproject.springboot.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import sampleproject.springboot.Dto.Studentdto;
import sampleproject.springboot.Repository.studentRepository;
import sampleproject.springboot.Service.StudentService;

@RestController
@RequestMapping("/student")
public class StudentController {

    @GetMapping("/login")
    public String display(){
        return "hello student";
    }

    @Autowired

    private StudentService studentService;
    @Autowired
    private studentRepository studentRepository;

    @PostMapping("/details")
    public String studentdetail(@RequestBody Studentdto studentdto){
        return studentService.Studentlogic(studentdto);
    }


}
