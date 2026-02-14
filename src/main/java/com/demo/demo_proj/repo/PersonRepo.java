package com.demo.demo_proj.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.demo_proj.entity.Person;

public interface PersonRepo extends JpaRepository<Person,Long>{
    
}
