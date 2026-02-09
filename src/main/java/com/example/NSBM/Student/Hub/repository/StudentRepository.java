package com.example.NSBM.Student.Hub.repository;



import com.example.NSBM.Student.Hub.Entity.Student;
import com.example.NSBM.Student.Hub.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    // Pagination සහ Sorting සඳහා JpaRepository මගින් පහසුකම් සපයයි.
}
