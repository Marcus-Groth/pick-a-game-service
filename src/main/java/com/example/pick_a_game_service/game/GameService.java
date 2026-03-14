package com.example.pick_a_game_service.game;

import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class GameService {

    private final GameRepository gameRepository;

    public GameService(final GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public GameDto getRandomGame(String platform) {
        var random = new Random();
        var gameListEntity = gameRepository.findByPlatform(platform);
        int randomNumber = random.nextInt(0, gameListEntity.size());
        var gameEntity = gameListEntity.get(randomNumber);
        return mapToDto(gameEntity);
    }

    private GameDto mapToDto(GameEntity gameEntity) {
        return new GameDto(
                gameEntity.getId(),
                gameEntity.getName(),
                gameEntity.getPlatform(),
                gameEntity.getDescription()
        );
    }
}