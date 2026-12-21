package com.spaceee39.tennis_scoreboard.dto.response;

import java.util.List;

public record MatchesResponseDto(
    List<MatchResponseDto> matchResponseDtoList,
    Long currentPage,
    Long totalPages
) {
}
