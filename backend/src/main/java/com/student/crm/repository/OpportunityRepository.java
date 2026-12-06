package com.student.crm.repository;
import com.student.crm.model.Opportunity;
import org.springframework.data.jpa.repository.JpaRepository;
public interface OpportunityRepository extends JpaRepository<Opportunity, Long> {}
