package ru.yandex.practicum.filmorate.storage.film;

import org.springframework.stereotype.Component;
import ru.yandex.practicum.filmorate.model.Film;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Component
public class InMemoryFilmStorage implements FilmStorage {
    private final Map<Long, Film> films = new HashMap<Long, Film>();
    private final Map<Long, Long> likes = new HashMap<>();

    @Override
    public Collection<Film> getAllFilms() {
        return films.values();
    }

    @Override
    public Film create(Film film) {
        film.setId(films.keySet()
                .stream()
                .mapToLong(id -> id)
                .max()
                .orElse(0L));

        films.put(film.getId(), film);
        return film;
    }

    @Override
    public Film update(Film film) {
        films.put(film.getId(), film);
        return film;
    }

    @Override
    public void deleteAllFilms() {
        films.clear();
    }

    @Override
    public Film getById(long id) {
        return films.get(id);
    }

    @Override
    public void addLike(Long filmId, Long userId) {
        Film film = getById(filmId);

        likes.put(filmId, userId);
        film.setLikes(film.getLikes() + 1);
    }

    @Override
    public void removeLike(Long filmId, Long userId) {
        Film film = getById(filmId);
        film.setLikes(film.getLikes() - 1);
    }
}
