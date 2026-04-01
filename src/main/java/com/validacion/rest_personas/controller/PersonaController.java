package com.validacion.rest_personas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.validacion.rest_personas.model.Persona;
import com.validacion.rest_personas.service.PersonaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController
@RequestMapping("api/v1/personas")
public class PersonaController {
    @Autowired
    private PersonaService personaService;

    @GetMapping
    public List<Persona> getPersonas() {
        return personaService.readAll();
    }

    @PostMapping
    public Persona postPersonas(@RequestBody Persona persona) {
        personaService.create(persona);
        return persona;
    }
    
    
}
