package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.entity.User;

/**
*JpaRepository is provided by Spring Data JPA
*It gives you ready-made CRUD operations (Create, Read, Update, Delete)
*/
@Repository
public interface UserRepository extends JpaRepository<User, Long>{

}
