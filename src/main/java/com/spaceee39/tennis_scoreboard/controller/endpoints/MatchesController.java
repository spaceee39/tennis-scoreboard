package com.spaceee39.tennis_scoreboard.controller.endpoints;

import com.spaceee39.tennis_scoreboard.dto.request.MatchRequestDto;
import com.spaceee39.tennis_scoreboard.dto.response.MatchesResponseDto;
import com.spaceee39.tennis_scoreboard.dto.response.SuccessMatchCreateDto;
import com.spaceee39.tennis_scoreboard.exceptions.NotFoundException;
import com.spaceee39.tennis_scoreboard.service.ScoreboardService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.RequestEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/matches")
public class MatchesController {

    @Autowired
    private ScoreboardService scoreboardService;

    @GetMapping
    public MatchesResponseDto getMatches(){
    throw new NotFoundException("aaaa");
    }

    @PostMapping
    public SuccessMatchCreateDto postMatches(@RequestBody @Valid MatchRequestDto matchReq){

    }
}
