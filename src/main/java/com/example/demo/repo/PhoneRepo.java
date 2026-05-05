package com.example.demo.repo;

import com.example.demo.entity.Phone;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhoneRepo extends JpaRepository<Phone,Integer> {
}
