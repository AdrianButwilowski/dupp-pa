package pl.chessarbiter.dto.registration;

import pl.chessarbiter.entity.TournamentRegistration;

public record RegistrationResponse(String id, String firstName, String lastName, Integer rating, String clubOrCity) {
    public static RegistrationResponse from(TournamentRegistration r) {
        return new RegistrationResponse(r.getId(), r.getFirstName(), r.getLastName(), r.getRating(), r.getClubOrCity());
    }
}
