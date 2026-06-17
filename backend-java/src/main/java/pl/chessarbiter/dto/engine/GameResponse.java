package pl.chessarbiter.dto.engine;

import pl.chessarbiter.entity.Game;
import pl.chessarbiter.entity.GameResult;

public record GameResponse(String id, Integer boardNumber, String whiteRegistrationId, String blackRegistrationId, GameResult result) {
    public static GameResponse from(Game g) {
        return new GameResponse(g.getId(), g.getBoardNumber(),
                g.getWhite() != null ? g.getWhite().getId() : null,
                g.getBlack() != null ? g.getBlack().getId() : null,
                g.getResult());
    }
}
