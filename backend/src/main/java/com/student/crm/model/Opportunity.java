package com.student.crm.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.math.BigDecimal;
@Entity @Table(name="opportunities")
public class Opportunity {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long opportunityId;
 @ManyToOne(optional=false) @JoinColumn(name="lead_id") private Lead lead;
 @NotBlank private String opportunityName; @NotNull @DecimalMin("0.0") private BigDecimal estimatedValue;
 private LocalDate expectedCloseDate; @NotBlank private String stage; private Integer probability;
 public Opportunity() {}
 public Long getOpportunityId(){return opportunityId;} public void setOpportunityId(Long v){opportunityId=v;}
 public Lead getLead(){return lead;} public void setLead(Lead v){lead=v;}
 public String getOpportunityName(){return opportunityName;} public void setOpportunityName(String v){opportunityName=v;}
 public BigDecimal getEstimatedValue(){return estimatedValue;} public void setEstimatedValue(BigDecimal v){estimatedValue=v;}
 public LocalDate getExpectedCloseDate(){return expectedCloseDate;} public void setExpectedCloseDate(LocalDate v){expectedCloseDate=v;}
 public String getStage(){return stage;} public void setStage(String v){stage=v;}
 public Integer getProbability(){return probability;} public void setProbability(Integer v){probability=v;}
}