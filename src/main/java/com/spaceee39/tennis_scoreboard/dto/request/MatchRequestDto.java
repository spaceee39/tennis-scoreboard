package com.spaceee39.tennis_scoreboard.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record MatchRequestDto (
        @NotBlank(message = "Имя первого теннисиста обязательно")
        @Size(max = 20, message = "Имя первого теннисиста не может быть больше чем 20 символов")
        String firstPlayerName,

        @NotBlank(message = "Имя второго теннисиста обязательно")
        @Size(max = 20, message = "Имя второго теннисиста не может быть больше чем 20 символов")
        String secondPlayerName) {}
