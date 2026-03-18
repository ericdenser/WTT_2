package br.mackenzie.mackleaps.wttbff.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
import org.springframework.security.core.Authentication;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.web.bind.annotation.PathVariable;
import br.mackenzie.mackleaps.wttbff.model.CharacterDTO;

@RestController
public class ControllerBFF {

    private static final Logger logger = LoggerFactory.getLogger(ControllerBFF.class);

    private final RestClient restClient;

    public ControllerBFF(RestClient restClient) {
        this.restClient = restClient;
    }

    @GetMapping("/api/character/{name}")
    public ResponseEntity<CharacterDTO> getHeroes(@PathVariable String name) {
        logger.info("Acessou charater");
        CharacterDTO characterDTO = restClient.get()
                .uri("http://localhost:8081/api/character/" + name)
                .retrieve()
                .body(CharacterDTO.class);

        return ResponseEntity.ok(characterDTO);
    }

    @GetMapping("/api/allCharacters")
    public ResponseEntity<List<CharacterDTO>> getAllCharacters() {
        logger.info("Acessou allCharater");
        List<CharacterDTO> characters = restClient.get()
                .uri("http://localhost:8081/api/allCharacters")
                .retrieve()
                .body(new ParameterizedTypeReference<List<CharacterDTO>>() {
                });

        if (characters.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(characters);
    }

   @GetMapping("/me")
    public ResponseEntity<Map<String, Object>> getMe(Authentication auth) {
        Map<String, Object> dadosUser = new HashMap<>();

        if (auth != null) {
            dadosUser.put("name", auth.getName());
            return ResponseEntity.ok(dadosUser);
        }
        
        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }
}

