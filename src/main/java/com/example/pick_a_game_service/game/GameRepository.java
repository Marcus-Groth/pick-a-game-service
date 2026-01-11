package com.example.pick_a_game_service.game;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

// This will be AUTO IMPLEMENTED by Spring into a Bean called gameRepository
// CRUD refers Create, Read, Update, Delete
@Repository
public interface GameRepository extends CrudRepository<GameEntity, Long> {
    List<GameEntity> findByPlatform(String platform);
}