package com.example.student.Repo;

import com.example.student.Entity.SEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SRepo extends JpaRepository<SEntity,Integer> {

}
