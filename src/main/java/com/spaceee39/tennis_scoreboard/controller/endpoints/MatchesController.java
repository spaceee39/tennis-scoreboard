package com.spaceee39.tennis_scoreboard.controller.endpoints;

import com.spaceee39.tennis_scoreboard.dto.response.MatchesResponseDto;
import com.spaceee39.tennis_scoreboard.service.ScoreboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController("/matches")
public class MatchesController {

    @Autowired
    private ScoreboardService scoreboardService;

    @GetMapping
    public MatchesResponseDto getMatches(@RequestParam("page")Long page, @RequestParam("player_name") String player_name){
    return scoreboardService.getAllMatches();
    }
}
