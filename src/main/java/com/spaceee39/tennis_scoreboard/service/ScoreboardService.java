package com.spaceee39.tennis_scoreboard.service;

import com.spaceee39.tennis_scoreboard.dto.request.MatchRequestDto;
import com.spaceee39.tennis_scoreboard.dto.response.MatchesResponseDto;
import com.spaceee39.tennis_scoreboard.dto.response.SuccessMatchCreateDto;
import com.spaceee39.tennis_scoreboard.model.Match;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class ScoreboardService {

    private Map<Match> activeMatches = new ConcurrentHashMap();

    public MatchesResponseDto getAllMatches(){
        return null;
    }

    public SuccessMatchCreateDto createMatch(MatchRequestDto matchRequestDto){

    }


}
