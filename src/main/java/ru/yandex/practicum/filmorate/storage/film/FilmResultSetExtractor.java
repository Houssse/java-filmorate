package ru.yandex.practicum.filmorate.storage.film;

import org.springframework.jdbc.core.ResultSetExtractor;
import ru.yandex.practicum.filmorate.mapper.FilmRowMapper;
import ru.yandex.practicum.filmorate.model.Film;
import ru.yandex.practicum.filmorate.model.Genre;
import ru.yandex.practicum.filmorate.model.Mpa;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

public class FilmResultSetExtractor implements ResultSetExtractor<List<Film>> {
    @Override
    public List<Film> extractData(ResultSet rs) throws SQLException {
        Map<Long, Film> filmsMap = new LinkedHashMap<>();
        FilmRowMapper mapper = new FilmRowMapper();

        while (rs.next()) {
            Long filmId = rs.getLong("id");
            Film film = filmsMap.get(filmId);

            if (film == null) {
                film = mapper.mapRow(rs, 0);
                film.setLikes(rs.getInt("likes_count"));
                film.setGenres(new HashSet<>());

                Mpa mpa = new Mpa();
                mpa.setId(rs.getInt("mpa_id"));
                mpa.setName(rs.getString("mpa_name"));
                film.setMpa(mpa);

                filmsMap.put(filmId, film);
            }

            Integer genreId = rs.getInt("genre_id");
            if (genreId != 0) {
                film.getGenres().add(new Genre(genreId, rs.getString("genre_name")));
            }
        }
        return new ArrayList<>(filmsMap.values());
    }
}