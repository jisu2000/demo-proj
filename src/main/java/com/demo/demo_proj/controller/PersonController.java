package com.demo.demo_proj.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.demo_proj.dto.request.PersonRequestDTO;
import com.demo.demo_proj.service.PersonService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/persons")
@RequiredArgsConstructor
public class PersonController {

    private final PersonService personService;

    @PostMapping
    public ResponseEntity<?> addPerson(
        @RequestBody PersonRequestDTO personRequestDTO
    ){
        return new ResponseEntity<>(personService.savePerson(personRequestDTO),HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getPersonById(@PathVariable Long id){
        return new ResponseEntity<>(personService.getPersonById(id),HttpStatus.OK);
    }

    @GetMapping
     public ResponseEntity<?> getAllPersons(){
        return new ResponseEntity<>(personService.getAllPersons(),HttpStatus.OK);
    }

    @PutMapping("/{id}")
     public ResponseEntity<?> updatePerson(
        @PathVariable Long id, 
        @RequestBody PersonRequestDTO personRequestDTO){
        return new ResponseEntity<>(personService.updatePerson(id, personRequestDTO),HttpStatus.OK);
     }




    
}
