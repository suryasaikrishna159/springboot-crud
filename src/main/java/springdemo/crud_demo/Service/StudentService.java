package springdemo.crud_demo.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import springdemo.crud_demo.Dtos.CreateRequestDto;
import springdemo.crud_demo.Dtos.CreateResponseDto;
import springdemo.crud_demo.Entity.Student;
import springdemo.crud_demo.Repository.StudentRepository;

@Service
public class StudentService {
    StudentRepository sr;

    public StudentService(StudentRepository ssr){
        this.sr=ssr;
    }

    public CreateResponseDto makeStudent(CreateRequestDto s){
        Student stu=mapToEntity(s);
        
        stu.setIsDeleted(false);
        Student createdStudent=sr.save(stu);

        return mapToDto(createdStudent);
    }

    public CreateResponseDto getStud(Long id){
        
        Optional<Student> s=sr.findByIdAndIsDeletedIsFalse(id);
        if(s.isEmpty()){
            return null;
        }

        CreateResponseDto dto=mapToDto(s.get());
        return dto;
    }

    public List<CreateResponseDto> getall(){
        List<Student> list=sr.findByIsDeletedIsFalse();
        List<CreateResponseDto> reslist=new ArrayList<>();
        
        for(int i=0;i<list.size();i++){
            Student s=list.get(i);
            
            reslist.add(mapToDto(s));
        }
        return reslist;
    }

    public Student putstud(Long id,Student s){

        

        Optional<Student> ss=sr.findByIdAndIsDeletedIsFalse(id);
        if(ss.isEmpty()){
            return null;
        }

        Student sss=ss.get();

        sss.setAge(s.getAge());
        sss.setEmail(s.getEmail());
        sss.setCourse(s.getCourse());
        sss.setRollno(s.getRollno());

        sr.save(sss);
        return sss;

    }

    public boolean deleteStudent(long id){

        if(!sr.existsById(id)){
            return false;
        }

        sr.deleteById(id);
        return true;
    }


    public boolean isdelestu(Long id){
        Optional<Student> istobedeleted=sr.findByIdAndIsDeletedIsFalse(id);

        if(istobedeleted.isEmpty()){
            return false;
        }

        Student sss=istobedeleted.get();
        sss.setIsDeleted(true);

        sr.save(sss);

        return true;
    }


    public Student mapToEntity(CreateRequestDto reqdto){

        Student s=new Student();
        s.setEmail(reqdto.getEmail());
        s.setAge(reqdto.getAge());
        s.setRollno(reqdto.getRollno());
        s.setCourse(reqdto.getCourse());
        s.setIsCreatedAt(LocalDateTime.now());
        s.setIsUpdatedAt(LocalDateTime.now());
        s.setIsDeleted(false);

        return s;
    }

    public CreateResponseDto mapToDto(Student s){
        CreateResponseDto rdto=new CreateResponseDto();

        rdto.setId(s.getId());
        rdto.setEmail(s.getEmail());
        rdto.setRollno(s.getRollno());
        rdto.setAge(s.getAge());
        rdto.setCourse(s.getCourse());
        rdto.setIsCreatedAt(s.getIsCreatedAt());
        rdto.setIsUpdatedAt(s.getIsUpdatedAt());

        return rdto;
    }
}
