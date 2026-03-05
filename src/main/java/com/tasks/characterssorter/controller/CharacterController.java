package com.tasks.characterssorter.controller;

import com.tasks.characterssorter.dto.CharacterResponse;
import com.tasks.characterssorter.dto.DataRequest;
import com.tasks.characterssorter.service.CharacterService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CharacterController {

    private final CharacterService characterService;
    public CharacterController(CharacterService characterService) {
        this.characterService = characterService;
    }

    @PostMapping("/process")
    public ResponseEntity<CharacterResponse> processCharacters(@Valid @RequestBody DataRequest request) {
        List<String> result = characterService.processCharacters(request.getData());
        CharacterResponse response = new CharacterResponse(result);

        return ResponseEntity.ok(response);
    }
}
