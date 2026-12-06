package com.student.crm.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.math.BigDecimal;
@Entity @Table(name="leads")
public class Lead {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long leadId;
 private String leadSource;
 @ManyToOne(optional=false) @JoinColumn(name="company_id") private Company company;
 @ManyToOne @JoinColumn(name="contact_id") private Contact contact;
 private String assignedTo; @NotNull private LocalDate createdDate=LocalDate.now();
 @NotBlank private String status="NEW"; private String rating; @Column(columnDefinition="TEXT") private String notes;
 public Lead() {}
 public Long getLeadId(){return leadId;} public void setLeadId(Long v){leadId=v;}
 public String getLeadSource(){return leadSource;} public void setLeadSource(String v){leadSource=v;}
 public Company getCompany(){return company;} public void setCompany(Company v){company=v;}
 public Contact getContact(){return contact;} public void setContact(Contact v){contact=v;}
 public String getAssignedTo(){return assignedTo;} public void setAssignedTo(String v){assignedTo=v;}
 public LocalDate getCreatedDate(){return createdDate;} public void setCreatedDate(LocalDate v){createdDate=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
 public String getRating(){return rating;} public void setRating(String v){rating=v;}
 public String getNotes(){return notes;} public void setNotes(String v){notes=v;}
}