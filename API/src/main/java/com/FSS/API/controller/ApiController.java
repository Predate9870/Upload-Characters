package com.FSS.API.controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ApiController {
    private List<String> characters = new ArrayList<>();

    @GetMapping(path = "/characters")
    public ResponseEntity<List<String>> getCharacters() {
        return ResponseEntity.ok(characters);
    }

    @PostMapping(path = "/characters")
    public ResponseEntity<String> addCharacter(@RequestBody String character) {
        characters.add(character);
        return ResponseEntity.ok("Personagem adicionado");
    }

    @DeleteMapping(path = "/characters")
    public ResponseEntity<String> clearCharacters() {
        characters.clear();
        return ResponseEntity.ok("Lista resetada");
    }
}