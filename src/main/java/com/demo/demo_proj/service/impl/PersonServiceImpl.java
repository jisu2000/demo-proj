package com.demo.demo_proj.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.demo_proj.dto.request.PersonRequestDTO;
import com.demo.demo_proj.dto.response.PersonResponseDTO;
import com.demo.demo_proj.entity.Person;
import com.demo.demo_proj.repo.PersonRepo;
import com.demo.demo_proj.service.PersonService;

@Service
public class PersonServiceImpl implements PersonService {
    @Autowired
    private PersonRepo personRepo;

    @Override
    public PersonResponseDTO savePerson(PersonRequestDTO personRequestDTO) {
        Person goingToSaved = mapRequestToPerson(personRequestDTO);
        Person saved = personRepo.save(goingToSaved);
        return mapPersonToResponse(saved);
    }

    @Override
    public PersonResponseDTO getPersonById(Long id) {
        Person person = personRepo.findById(id).orElseThrow(
                () -> new RuntimeException("Person not found with id: " + id));
        return mapPersonToResponse(person);
    }

    @Override
    public List<PersonResponseDTO> getAllPersons() {
        List<Person> persons = personRepo.findAll();
        return persons.stream().map(this::mapPersonToResponse).toList();
    }

    @Override
    public PersonResponseDTO updatePerson(Long id, PersonRequestDTO personRequestDTO) {
        Person person = personRepo.findById(id).orElseThrow(
                () -> new RuntimeException("Person not found with id: " + id));

        person.setEmail(null != personRequestDTO.getEmail() ? personRequestDTO.getEmail() : person.getEmail());
        person.setName(null != personRequestDTO.getName() ? personRequestDTO.getName() : person.getName());
        Person updated = personRepo.save(person);
        return mapPersonToResponse(updated);

    }

    private Person mapRequestToPerson(PersonRequestDTO personRequestDTO) {
        Person person = new Person();
        person.setName(personRequestDTO.getName());
        person.setEmail(personRequestDTO.getEmail());
        return person;

    }

    private PersonResponseDTO mapPersonToResponse(Person person) {
        PersonResponseDTO personResponseDTO = new PersonResponseDTO();
        personResponseDTO.setId(person.getId());
        personResponseDTO.setName(person.getName());
        personResponseDTO.setEmail(person.getEmail());
        return personResponseDTO;
    }
}
