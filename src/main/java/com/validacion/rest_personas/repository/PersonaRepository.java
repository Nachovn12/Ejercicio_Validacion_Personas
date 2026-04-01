package com.validacion.rest_personas.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.validacion.rest_personas.model.Persona;

@Repository
public class PersonaRepository {
    private List<Persona> people = new ArrayList<>();

    public List<Persona> listarPersonas() {
        return people;
    }

    public Persona crearPersona(Persona persona) {
        people.add(persona);
        return persona;
    }
}
