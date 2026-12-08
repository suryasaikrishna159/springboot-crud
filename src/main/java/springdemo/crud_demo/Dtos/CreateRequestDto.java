package springdemo.crud_demo.Dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateRequestDto {

    @Email(message="provide correct email")
    private String email;

    @NotNull 
    private Integer rollno;

    @NotNull
    private int age;

    @NotBlank 
    private String course;


    public void setEmail(String e){
        this.email=e;
    }
    public void setRollno(Integer r){
        this.rollno=r;
    }
    public void setAge(int a){
        this.age=a;
    }
    public void setCourse(String c){
        this.course=c;
    }

    public String getEmail(){
        return email;
    }
    public Integer getRollno(){
        return rollno;
    }
    public int getAge(){
        return age;
    }
    public String getCourse(){
        return course;
    }
}
