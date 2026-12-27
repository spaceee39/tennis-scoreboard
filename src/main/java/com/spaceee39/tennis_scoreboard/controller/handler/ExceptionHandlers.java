package com.spaceee39.tennis_scoreboard.controller.handler;

import com.spaceee39.tennis_scoreboard.exceptions.ConfigLoadException;
import com.spaceee39.tennis_scoreboard.exceptions.NotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.spaceee39.tennis_scoreboard.dto.respose.ErrorResponseDto;

@RestControllerAdvice
public class ExceptionHandlers {

    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(HttpStatus.BAD_GATEWAY)
    public ErrorResponse handleNotFoundException(NotFoundException e){
        return null;
    }




}
