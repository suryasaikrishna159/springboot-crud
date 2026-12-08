package springdemo.crud_demo.Dtos;

import java.time.LocalDateTime;

public class CreateResponseDto {
    private Long id;

    private String email;
    private int rollno;
    private int age;
    private String course;

    private LocalDateTime isCreatedAt;
    private LocalDateTime isUpdatedAt;

    public void setIsCreatedAt(LocalDateTime t){
        isCreatedAt=t;
    }
    public LocalDateTime getIsCreatedAt(){
        return isCreatedAt;
    }

    public void setIsUpdatedAt(LocalDateTime t){
        isUpdatedAt=t;
    }
    public LocalDateTime getIsUpdatedAt(){
        return isUpdatedAt;
    }

    public void setId(Long i){
        this.id=i;
    }
    public long getId(){
        return id;
    }

    public void setEmail(String e){
        this.email=e;
    }
    public void setRollno(int r){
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
    public int getRollno(){
        return rollno;
    }
    public int getAge(){
        return age;
    }
    public String getCourse(){
        return course;
    }
}
