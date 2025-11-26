package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/persons")
public class RESTcontroller {

    private final ServicePerson service;

    public RESTcontroller(ServicePerson service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<?> getPeople() {
        return ResponseEntity.ok(service.getPeople());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPerson(@PathVariable int id) {Person p = service.getPerson(id);
        if (p == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Osba z id " + id + " nie istnieje");
        }
        return ResponseEntity.ok(p);
    }

    @PostMapping
    public ResponseEntity<?> addPerson(@RequestBody Person person) {
        service.addPerson(person);
        return ResponseEntity.status(HttpStatus.CREATED).body(person);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updatePerson(@PathVariable int id, @RequestBody Person newPerson) {
        Person updated = service.setPerson(id, newPerson);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Błąd zmiany danych. Osoba o " + id + " nie istnieje");
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletePerson(@PathVariable int id) {
        Person removed = service.removePerson(id);
        if (removed == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Brak możliwości usunięcia. Osoba o id " + id + " nie istnieje");
        }
        return ResponseEntity.ok("Usunięto osobę o id " + id);
    }
}
