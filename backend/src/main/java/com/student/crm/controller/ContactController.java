package com.student.crm.controller;
import com.student.crm.model.Contact;
import com.student.crm.repository.ContactRepository;
import com.student.crm.repository.CompanyRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.web.server.ResponseStatusException;
import jakarta.validation.Valid;
import java.util.List;
@RestController
@RequestMapping("/api/contacts")
@CrossOrigin(origins="http://localhost:4200")
public class ContactController {
 private final ContactRepository repo;
 private final CompanyRepository companyRepo; public ContactController(ContactRepository r, CompanyRepository c){repo=r;companyRepo=c;}
 @GetMapping public List<Contact> all(){return repo.findAll();}
 @GetMapping("/{id}") public Contact one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"));}
 @PostMapping public ResponseEntity<Contact> create(@Valid @RequestBody Contact body){if(body.getCompany()!=null && body.getCompany().getCompanyId()!=null) body.setCompany(companyRepo.findById(body.getCompany().getCompanyId()).orElseThrow(()->new ResponseStatusException(HttpStatus.BAD_REQUEST,"Company not found"))); return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(body));}
 @PutMapping("/{id}") public Contact update(@PathVariable Long id,@Valid @RequestBody Contact body){if(!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"); body.setContactId(id); if(body.getCompany()!=null && body.getCompany().getCompanyId()!=null) body.setCompany(companyRepo.findById(body.getCompany().getCompanyId()).orElseThrow(()->new ResponseStatusException(HttpStatus.BAD_REQUEST,"Company not found"))); return repo.save(body);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){if(!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"); try{repo.deleteById(id);}catch(Exception e){throw new ResponseStatusException(HttpStatus.CONFLICT,"Cannot delete: this record is referenced by another record");} return ResponseEntity.noContent().build();}
}
