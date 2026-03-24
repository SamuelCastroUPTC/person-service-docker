package co.edu.uptc.personservice.controller;

import co.edu.uptc.personservice.dto.ApiResponse;
import co.edu.uptc.personservice.dto.PersonDto;
import co.edu.uptc.personservice.dto.PersonRequest;
import co.edu.uptc.personservice.dto.PersonResponse;
import co.edu.uptc.personservice.service.PersonService;
import org.springframework.web.bind.annotation.*;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.List;

@RestController
@RequestMapping("/people")
public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    /**
     * Obtiene la IP local del servidor.
     *
     * @return La dirección IP de la máquina donde se ejecuta la aplicación.
     * @throws IllegalStateException si no se puede obtener la IP.
     */
    private String getServerIp() {
        try {
            return InetAddress.getLocalHost().getHostAddress();
        } catch (UnknownHostException e) {
            throw new IllegalStateException("No se pudo obtener la dirección IP del servidor", e);
        }
    }

    @PostMapping
    public ApiResponse<PersonResponse> createPerson(@RequestBody PersonRequest request) {
        PersonResponse personResponse = personService.save(request);
        return new ApiResponse<>(getServerIp(), personResponse);
    }

    @GetMapping
    public ApiResponse<List<PersonDto>> getPeople() {
        List<PersonDto> peopleList = personService.getAll();
        return new ApiResponse<>(getServerIp(), peopleList);
    }
}
