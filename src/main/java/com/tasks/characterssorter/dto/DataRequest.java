package com.tasks.characterssorter.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class DataRequest {

    public DataRequest(String data) {
        this.data = data;
    }

    @NotBlank
    private String data;
}
