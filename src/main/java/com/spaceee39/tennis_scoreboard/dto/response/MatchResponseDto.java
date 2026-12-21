package com.spaceee39.tennis_scoreboard.dto.response;

public record MatchResponseDto(
        String firstPlayerName,
        String secondPlayerName,
        String winnerName
) {
}
