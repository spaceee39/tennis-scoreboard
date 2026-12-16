package com.spaceee39.tennis_scoreboard.controller.handler;

import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ExceptionHandler {

    /*
    Пример
    @ExceptionHandler(NotFoundException.class)
    @ResponseStatus(....)
    public ErrorResponseDto handleNotFoundException(NotFoundException e){
        return new ErrorResponseDto("invalidJsonBody");
    }

     */
}
