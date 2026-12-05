package com.example.partiel.models.response;

import lombok.Data;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
public class ErrorMsg {

    private int status;

    private String message;

}