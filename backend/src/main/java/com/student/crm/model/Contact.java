package com.student.crm.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.math.BigDecimal;
@Entity @Table(name="contacts")
public class Contact {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long contactId;
 @ManyToOne(optional=false) @JoinColumn(name="company_id") private Company company;
 @NotBlank private String firstName; @NotBlank private String lastName; private String designation;
 @Email @NotBlank @Column(unique=true) private String email; private String phone;
 public Contact() {}
 public Long getContactId(){return contactId;} public void setContactId(Long v){contactId=v;}
 public Company getCompany(){return company;} public void setCompany(Company v){company=v;}
 public String getFirstName(){return firstName;} public void setFirstName(String v){firstName=v;}
 public String getLastName(){return lastName;} public void setLastName(String v){lastName=v;}
 public String getDesignation(){return designation;} public void setDesignation(String v){designation=v;}
 public String getEmail(){return email;} public void setEmail(String v){email=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
}