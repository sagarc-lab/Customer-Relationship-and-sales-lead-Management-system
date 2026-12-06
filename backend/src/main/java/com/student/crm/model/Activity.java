package com.student.crm.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.math.BigDecimal;
@Entity @Table(name="activities")
public class Activity {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long activityId;
 @ManyToOne(optional=false) @JoinColumn(name="lead_id") private Lead lead;
 @NotBlank private String activityType; @NotBlank private String subject;
 private LocalDate dueDate; private LocalDate completedDate; private String outcome;
 @Column(columnDefinition="TEXT") private String notes;
 public Activity() {}
 public Long getActivityId(){return activityId;} public void setActivityId(Long v){activityId=v;}
 public Lead getLead(){return lead;} public void setLead(Lead v){lead=v;}
 public String getActivityType(){return activityType;} public void setActivityType(String v){activityType=v;}
 public String getSubject(){return subject;} public void setSubject(String v){subject=v;}
 public LocalDate getDueDate(){return dueDate;} public void setDueDate(LocalDate v){dueDate=v;}
 public LocalDate getCompletedDate(){return completedDate;} public void setCompletedDate(LocalDate v){completedDate=v;}
 public String getOutcome(){return outcome;} public void setOutcome(String v){outcome=v;}
 public String getNotes(){return notes;} public void setNotes(String v){notes=v;}
}