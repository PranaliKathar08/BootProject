package com.example.demo.repoInterface;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Student;

@Repository
public interface HomeRepo extends CrudRepository<Student, Integer>{

}
