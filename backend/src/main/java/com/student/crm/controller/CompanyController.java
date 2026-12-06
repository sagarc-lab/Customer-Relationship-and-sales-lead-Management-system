package com.student.crm.controller;
import com.student.crm.model.Company;
import com.student.crm.repository.CompanyRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.web.server.ResponseStatusException;
import jakarta.validation.Valid;
import java.util.List;
@RestController
@RequestMapping("/api/companies")
@CrossOrigin(origins="http://localhost:4200")
public class CompanyController {
 private final CompanyRepository repo;
 public CompanyController(CompanyRepository r){repo=r;}
 @GetMapping public List<Company> all(){return repo.findAll();}
 @GetMapping("/{id}") public Company one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"));}
 @PostMapping public ResponseEntity<Company> create(@Valid @RequestBody Company body){ return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(body));}
 @PutMapping("/{id}") public Company update(@PathVariable Long id,@Valid @RequestBody Company body){if(!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"); body.setCompanyId(id);  return repo.save(body);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){if(!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"); try{repo.deleteById(id);}catch(Exception e){throw new ResponseStatusException(HttpStatus.CONFLICT,"Cannot delete: this record is referenced by another record");} return ResponseEntity.noContent().build();}
}
