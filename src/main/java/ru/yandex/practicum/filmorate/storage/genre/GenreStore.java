package ru.yandex.practicum.filmorate.storage.genre;

import ru.yandex.practicum.filmorate.model.Genre;

import java.util.Collection;

public interface GenreStore {
    Collection<Genre> getAllGenres();

    Genre getGenreById(Integer id);
}
