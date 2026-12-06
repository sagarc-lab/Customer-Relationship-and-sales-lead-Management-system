package com.student.crm.controller;
import com.student.crm.model.Lead;
import com.student.crm.repository.LeadRepository;
import com.student.crm.repository.CompanyRepository;
import com.student.crm.repository.ContactRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.web.server.ResponseStatusException;
import jakarta.validation.Valid;
import java.util.List;
@RestController
@RequestMapping("/api/leads")
@CrossOrigin(origins="http://localhost:4200")
public class LeadController {
 private final LeadRepository repo;
 private final CompanyRepository companyRepo; private final ContactRepository contactRepo; public LeadController(LeadRepository r, CompanyRepository c, ContactRepository ct){repo=r;companyRepo=c;contactRepo=ct;}
 @GetMapping public List<Lead> all(){return repo.findAll();}
 @GetMapping("/{id}") public Lead one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"));}
 @PostMapping public ResponseEntity<Lead> create(@Valid @RequestBody Lead body){if(body.getCompany()!=null && body.getCompany().getCompanyId()!=null) body.setCompany(companyRepo.findById(body.getCompany().getCompanyId()).orElseThrow(()->new ResponseStatusException(HttpStatus.BAD_REQUEST,"Company not found"))); if(body.getContact()!=null && body.getContact().getContactId()!=null) body.setContact(contactRepo.findById(body.getContact().getContactId()).orElseThrow(()->new ResponseStatusException(HttpStatus.BAD_REQUEST,"Contact not found"))); return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(body));}
 @PutMapping("/{id}") public Lead update(@PathVariable Long id,@Valid @RequestBody Lead body){if(!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"); body.setLeadId(id); if(body.getCompany()!=null && body.getCompany().getCompanyId()!=null) body.setCompany(companyRepo.findById(body.getCompany().getCompanyId()).orElseThrow(()->new ResponseStatusException(HttpStatus.BAD_REQUEST,"Company not found"))); if(body.getContact()!=null && body.getContact().getContactId()!=null) body.setContact(contactRepo.findById(body.getContact().getContactId()).orElseThrow(()->new ResponseStatusException(HttpStatus.BAD_REQUEST,"Contact not found"))); return repo.save(body);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){if(!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"); try{repo.deleteById(id);}catch(Exception e){throw new ResponseStatusException(HttpStatus.CONFLICT,"Cannot delete: this record is referenced by another record");} return ResponseEntity.noContent().build();}
}
