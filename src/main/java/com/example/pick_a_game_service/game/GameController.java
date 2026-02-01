package com.example.pick_a_game_service.game;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping()
public class GameController {

    private final GameService gameService;

    public GameController(final GameService gameService) {
        this.gameService = gameService;
    }

    @CrossOrigin(origins = "http://localhost:3000/")
    @GetMapping("/api/v1/games/{platform}")
    @Operation(summary = "Pick a random game by platform", description = "Return 200 if game exists")
    @ApiResponse(responseCode = "200", description = "Game found", content = @Content(mediaType = "application/json"))
    public ResponseEntity<GameDto> getRandomGame(@PathVariable("platform") String platform) {
        return new ResponseEntity<>(gameService.getRandomGame(platform), HttpStatus.OK);
    }
}