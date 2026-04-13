package com.learn.layered.dto;

import com.learn.layered.model.Todo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateToDoResponse {
        private Long id;
        private String title;
        private String description;
        private boolean completed;


    public CreateToDoResponse(Todo saved) {
    }
}

