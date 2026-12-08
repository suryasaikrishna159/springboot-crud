package springdemo.crud_demo.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import springdemo.crud_demo.Entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long>{
    Optional<Student> findByIdAndIsDeletedIsFalse(Long id);

    List<Student> findByIsDeletedIsFalse();
}
