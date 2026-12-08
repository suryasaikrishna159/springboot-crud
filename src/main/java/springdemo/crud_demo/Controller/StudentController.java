package springdemo.crud_demo.Controller;

import java.util.List;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import springdemo.crud_demo.Dtos.CreateRequestDto;
import springdemo.crud_demo.Dtos.CreateResponseDto;
import springdemo.crud_demo.Entity.Student;
import springdemo.crud_demo.Service.StudentService;

import jakarta.validation.Valid;

//at present not returning dtos for update operation (5-11-26)

@RestController
@RequestMapping("/api/students")
public class StudentController {
    StudentService ss;

    public StudentController(StudentService ss){
        this.ss=ss;
    }
    
    @PostMapping("/create")
    public ResponseEntity<CreateResponseDto> createStudent(@Valid @RequestBody CreateRequestDto s){
        CreateResponseDto createdStudent=ss.makeStudent(s);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdStudent);
    }

    @GetMapping("/get")
    public ResponseEntity<CreateResponseDto> getStudent(@RequestParam Long id){
        CreateResponseDto resp=ss.getStud(id);

        if(resp==null){
            return  ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(resp);
    }
    
    @GetMapping("/getAll")
    public ResponseEntity<List<CreateResponseDto>> getAllStudents(){
        List<CreateResponseDto> allstuds=ss.getall();
        if(allstuds.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(allstuds);
    }

    @PutMapping("/put/{id}")
    public ResponseEntity<Student> putMethodName(@PathVariable Long id, @RequestBody Student s) {
        Student stu=ss.putstud(id,s);

        if(stu==null) return ResponseEntity.notFound().build();
        
        return ResponseEntity.ok(stu);
    }

    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteStudent(@RequestParam long id){
        boolean isdeleted=ss.deleteStudent(id);

        if(!isdeleted){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("record deleted");
    }

    @PatchMapping("/soft-delete")
    public ResponseEntity<String> softdelete(@RequestParam Long id){
        boolean isdel=ss.isdelestu(id);

        if(!isdel){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("record soft-deleted");
    }

}
