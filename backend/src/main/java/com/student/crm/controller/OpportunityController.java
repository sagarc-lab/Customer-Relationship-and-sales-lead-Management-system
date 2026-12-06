package com.student.crm.controller;
import com.student.crm.model.Opportunity;
import com.student.crm.repository.OpportunityRepository;
import com.student.crm.repository.LeadRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.web.server.ResponseStatusException;
import jakarta.validation.Valid;
import java.util.List;
@RestController
@RequestMapping("/api/opportunities")
@CrossOrigin(origins="http://localhost:4200")
public class OpportunityController {
 private final OpportunityRepository repo;
 private final LeadRepository leadRepo; public OpportunityController(OpportunityRepository r, LeadRepository x){repo=r;leadRepo=x;}
 @GetMapping public List<Opportunity> all(){return repo.findAll();}
 @GetMapping("/{id}") public Opportunity one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"));}
 @PostMapping public ResponseEntity<Opportunity> create(@Valid @RequestBody Opportunity body){if(body.getLead()!=null && body.getLead().getLeadId()!=null) body.setLead(leadRepo.findById(body.getLead().getLeadId()).orElseThrow(()->new ResponseStatusException(HttpStatus.BAD_REQUEST,"Lead not found"))); return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(body));}
 @PutMapping("/{id}") public Opportunity update(@PathVariable Long id,@Valid @RequestBody Opportunity body){if(!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"); body.setOpportunityId(id); if(body.getLead()!=null && body.getLead().getLeadId()!=null) body.setLead(leadRepo.findById(body.getLead().getLeadId()).orElseThrow(()->new ResponseStatusException(HttpStatus.BAD_REQUEST,"Lead not found"))); return repo.save(body);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){if(!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"); try{repo.deleteById(id);}catch(Exception e){throw new ResponseStatusException(HttpStatus.CONFLICT,"Cannot delete: this record is referenced by another record");} return ResponseEntity.noContent().build();}
}
