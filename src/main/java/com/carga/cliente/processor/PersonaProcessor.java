package com.carga.cliente.processor;

import com.carga.cliente.model.Persona;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.stereotype.Component;


@Component
public class PersonaProcessor implements ItemProcessor<Persona, Persona> {
    private Log logger = LogFactory.getLog(getClass());

    @Override
    public Persona process(Persona persona) {

        logger.info(getClass() + " - entrando metodo"+getClass().getDeclaredMethods() +" - ");
        if (persona.getEdad() < 18) {
            return null; // Filtra menores de edad
        }

        persona.setNombre(persona.getNombre().toUpperCase());
        return persona;
    }
}