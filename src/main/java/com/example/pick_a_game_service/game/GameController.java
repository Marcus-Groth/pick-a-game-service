package com.example.pick_a_game_service.game;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping() // This means URL's start with /demo (after Application path)
public class GameController {

    private final GameService gameService;

    public GameController(final GameService gameService) {
        this.gameService = gameService;
    }

    // CrossOrigin
    // ResponseEntity represents the whole HTTP response: status code, headers, and body
    // body: GameDto, status code: 200
    @CrossOrigin(origins = "http://localhost:3000/")
    @GetMapping("/api/v1/games/{platform}")
    @ResponseBody
    public ResponseEntity<GameDto> getRandomGame(@PathVariable("platform") String platform) {
        return new ResponseEntity<>(gameService.getRandomGame(platform), HttpStatus.OK);
    }
}