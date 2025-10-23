package com.example.user.demo.repository;

import com.example.user.demo.entities.UserEntitie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<UserEntitie, Long> {
}
