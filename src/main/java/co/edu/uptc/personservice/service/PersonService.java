package co.edu.uptc.personservice.service;

import co.edu.uptc.personservice.dto.PersonDto;
import co.edu.uptc.personservice.dto.PersonRequest;
import co.edu.uptc.personservice.dto.PersonResponse;
import co.edu.uptc.personservice.model.Person;
import co.edu.uptc.personservice.repository.PersonRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonService {
    
    private final PersonRepository personRepository;

    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    /**
     * Obtiene todas las personas y las convierte a DTOs.
     *
     * @return Lista de PersonDto
     */
    public List<PersonDto> getAll() {
        return personRepository.findAll()
                .stream()
                .map(person -> {
                    PersonDto dto = new PersonDto();
                    dto.setName(person.getName());
                    dto.setLastName(person.getLastName());
                    dto.setAge(person.getAge());
                    return dto;
                })
                .toList();
    }

    /**
     * Guarda una nueva persona.
     *
     * @param request Datos de la persona a guardar
     * @return PersonResponse con la información guardada
     */
    public PersonResponse save(PersonRequest request) {
        Person newPerson = savePerson(request);

        PersonResponse response = new PersonResponse();
        response.setId(newPerson.getId());
        response.setName(newPerson.getName());
        response.setLastName(newPerson.getLastName());
        response.setAge(newPerson.getAge());
        response.setMessage("Persona Registrada");

        return response;
    }

    /**
     * Crea y persiste una nueva persona en la base de datos.
     *
     * @param request Datos de la persona
     * @return Person guardada con ID generado
     */
    private Person savePerson(PersonRequest request) {
        Person person = new Person();
        person.setName(request.getName());
        person.setLastName(request.getLastName());
        person.setAge(request.getAge());

        return personRepository.save(person);
    }
}

