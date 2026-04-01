package com.validacion.rest_personas.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.validacion.rest_personas.model.Persona;
import com.validacion.rest_personas.repository.PersonaRepository;

@Service
public class PersonaService {
    @Autowired
    private PersonaRepository personaRepository;

    public List<Persona> readAll() {
        return personaRepository.listarPersonas();
    }

    public Persona create(Persona persona) {
        return personaRepository.crearPersona(persona);
    }
}
