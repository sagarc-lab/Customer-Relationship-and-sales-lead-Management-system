package com.student.crm.controller;
import com.student.crm.model.Activity;
import com.student.crm.repository.ActivityRepository;
import com.student.crm.repository.LeadRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import org.springframework.web.server.ResponseStatusException;
import jakarta.validation.Valid;
import java.util.List;
@RestController
@RequestMapping("/api/activities")
@CrossOrigin(origins="http://localhost:4200")
public class ActivityController {
 private final ActivityRepository repo;
 private final LeadRepository leadRepo; public ActivityController(ActivityRepository r, LeadRepository x){repo=r;leadRepo=x;}
 @GetMapping public List<Activity> all(){return repo.findAll();}
 @GetMapping("/{id}") public Activity one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"));}
@PostMapping
public ResponseEntity<Activity> create(@Valid @RequestBody Activity body) {

    if (body.getLead() != null && body.getLead().getLeadId() != null) {

        body.setLead(
            leadRepo.findById(body.getLead().getLeadId())
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Lead not found"
                ))
        );
    }

    return ResponseEntity.status(HttpStatus.CREATED).body(repo.save(body));
}
 @PutMapping("/{id}") public Activity update(@PathVariable Long id,@Valid @RequestBody Activity body){if(!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"); body.setActivityId(id); if(body.getLead()!=null && body.getLead().getLeadId()!=null) body.setLead(leadRepo.findById(body.getLead().getLeadId()).orElseThrow(()->new ResponseStatusException(HttpStatus.BAD_REQUEST,"Lead not found"))); return repo.save(body);}
 @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){if(!repo.existsById(id)) throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Record not found"); try{repo.deleteById(id);}catch(Exception e){throw new ResponseStatusException(HttpStatus.CONFLICT,"Cannot delete: this record is referenced by another record");} return ResponseEntity.noContent().build();}
}
