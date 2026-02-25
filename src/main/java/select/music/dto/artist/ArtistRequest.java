package select.music.dto.artist;

import select.music.domain.artist.ArtistType;

import java.time.LocalDate;

public record ArtistRequest(
        String name,
        LocalDate foundation,
        ArtistType type
) {
}
