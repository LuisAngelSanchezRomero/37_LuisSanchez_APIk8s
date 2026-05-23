package pe.edu.vallegrande.Luis_persona_rest.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.edu.vallegrande.Luis_persona_rest.model.Persona;
import pe.edu.vallegrande.Luis_persona_rest.repository.PersonaRepository;
import pe.edu.vallegrande.Luis_persona_rest.service.PersonaService;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class PersonaServiceImpl implements PersonaService {

    private final PersonaRepository repository;

    @Override
    public Flux<Persona> findAll() {
        return repository.findAll();
    }

    @Override
    public Mono<Persona> findById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Mono<Persona> save(Persona persona) {
        return repository.save(persona);
    }

    @Override
    public Mono<Persona> update(Long id, Persona persona) {
        return repository.findById(id)
                .flatMap(personaExistente -> {
                    personaExistente.setNombre(persona.getNombre());
                    personaExistente.setApellido(persona.getApellido());
                    personaExistente.setEmail(persona.getEmail());
                    return repository.save(personaExistente);
                });
    }

    @Override
    public Mono<Void> deleteById(Long id) {
        return repository.deleteById(id);
    }
}