package com.tasks.characterssorter.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
public class CharacterResponse {

    private List<String> result;

    public CharacterResponse(List<String> result) {
        this.result = result;
    }

}
