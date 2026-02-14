package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entity.EmailDetails;
@Repository

public interface EmailRepository extends JpaRepository<EmailDetails, Long>{

}
