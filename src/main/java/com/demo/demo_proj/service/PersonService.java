package com.demo.demo_proj.service;

import java.util.List;

import com.demo.demo_proj.dto.request.PersonRequestDTO;
import com.demo.demo_proj.dto.response.PersonResponseDTO;

public interface PersonService {
    PersonResponseDTO savePerson(PersonRequestDTO personRequestDTO);
    PersonResponseDTO getPersonById(Long id);
    List<PersonResponseDTO> getAllPersons();
    PersonResponseDTO updatePerson(Long id, PersonRequestDTO personRequestDTO);
}
