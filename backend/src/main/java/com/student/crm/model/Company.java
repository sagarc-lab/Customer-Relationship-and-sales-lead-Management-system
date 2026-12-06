package com.student.crm.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.math.BigDecimal;
@Entity @Table(name="companies")
public class Company {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long companyId;
 @NotBlank private String companyName; private String industry; private String website; private String city; private String phone;
 @NotBlank private String status="ACTIVE";
 public Company() {}
 public Long getCompanyId(){return companyId;} public void setCompanyId(Long v){companyId=v;}
 public String getCompanyName(){return companyName;} public void setCompanyName(String v){companyName=v;}
 public String getIndustry(){return industry;} public void setIndustry(String v){industry=v;}
 public String getWebsite(){return website;} public void setWebsite(String v){website=v;}
 public String getCity(){return city;} public void setCity(String v){city=v;}
 public String getPhone(){return phone;} public void setPhone(String v){phone=v;}
 public String getStatus(){return status;} public void setStatus(String v){status=v;}
}