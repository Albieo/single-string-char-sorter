package com.tasks.characterssorter.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class CharacterResponse {

    private List<String> word;

    public CharacterResponse(List<String> word) {
        this.word = word;
    }

}
