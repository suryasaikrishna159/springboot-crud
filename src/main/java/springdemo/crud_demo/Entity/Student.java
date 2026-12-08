package springdemo.crud_demo.Entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity 
public class Student {
    
    @Id 
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    private String email;
    private int rollno;
    private int age;
    private String course;
    private boolean isDeleted;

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

    public void setIsDeleted(boolean status){
        isDeleted=status;
    }
    public boolean getIsDeleted(){
        return isDeleted;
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
