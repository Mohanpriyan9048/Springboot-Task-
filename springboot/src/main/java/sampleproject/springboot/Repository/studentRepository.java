package sampleproject.springboot.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sampleproject.springboot.Entity.StudentEntity;

public interface studentRepository extends JpaRepository<StudentEntity,Integer> {
}
