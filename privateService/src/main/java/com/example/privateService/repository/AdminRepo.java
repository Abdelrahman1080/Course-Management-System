package com.example.privateService.repository;

import com.example.privateService.entity.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepo extends JpaRepository<Admin, Long>{
    Admin findByEmail(String email);
}
