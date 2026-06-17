package pl.chessarbiter.dto.tournament;

import pl.chessarbiter.entity.Tournament;
import java.time.Instant;

public record TournamentDetailResponse(String id, String name, String slug, TournamentDisplayStatus status, Instant startDate) {
    public static TournamentDetailResponse from(Tournament t) {
        return new TournamentDetailResponse(t.getId(), t.getName(), t.getSlug(), mapStatus(t.getStatus()), t.getStartDate());
    }
    private static TournamentDisplayStatus mapStatus(pl.chessarbiter.entity.TournamentStatus s) {
        return switch (s) {
            case DRAFT -> TournamentDisplayStatus.DRAFT;
            case CANCELLED -> TournamentDisplayStatus.CANCELLED;
            case PUBLISHED, REGISTRATION_CLOSED -> TournamentDisplayStatus.SCHEDULED;
            case IN_PROGRESS -> TournamentDisplayStatus.IN_PROGRESS;
            case FINISHED -> TournamentDisplayStatus.FINISHED;
        };
    }
}
