package pl.chessarbiter.dto.engine;

public record StandingResponse(String registrationId, String playerName, Double points, Integer rank) {}
