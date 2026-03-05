package com.tasks.characterssorter.service;

import org.springframework.stereotype.Service;


import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CharacterService {

    public List<String> processCharacters(String input) {
        if (input == null || input.trim().isEmpty()) {
            return Collections.emptyList();
        }

        return input.chars()
                .mapToObj(c -> String.valueOf((char) c))
                .sorted()
                .collect(Collectors.toList());
    }
}
