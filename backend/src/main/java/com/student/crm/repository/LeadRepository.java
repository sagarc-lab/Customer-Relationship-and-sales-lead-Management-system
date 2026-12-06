package com.student.crm.repository;
import com.student.crm.model.Lead;
import org.springframework.data.jpa.repository.JpaRepository;
public interface LeadRepository extends JpaRepository<Lead, Long> {}
