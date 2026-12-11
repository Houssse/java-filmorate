package ru.yandex.practicum.filmorate.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import ru.yandex.practicum.filmorate.exception.NotFoundException;
import ru.yandex.practicum.filmorate.model.Genre;
import ru.yandex.practicum.filmorate.storage.genre.GenreStore;

import java.util.Collection;

@Service
public class GenreService {
    private final GenreStore genreStore;

    public GenreService(@Qualifier("genreDbStorage") GenreStore genreStore) {
        this.genreStore = genreStore;
    }

    public Collection<Genre> getAllGenres() {
        return genreStore.getAllGenres();
    }

    public Genre getGenreById(Integer id) {
        if (genreStore.getGenreById(id) == null) {
            throw new NotFoundException("Genre with id " + id + " not found");
        }
        return genreStore.getGenreById(id);
    }
}
