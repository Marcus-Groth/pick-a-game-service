package com.example.pick_a_game_service.game;

public record GameDto(
        Long id,
        String name,
        String platform,
        String description
) {}
