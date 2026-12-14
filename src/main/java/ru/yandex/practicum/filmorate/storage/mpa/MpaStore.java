package ru.yandex.practicum.filmorate.storage.mpa;

import ru.yandex.practicum.filmorate.model.Mpa;

import java.util.Collection;

public interface MpaStore {
    Collection<Mpa> getAllMpa();

    Mpa getMapById(Integer idMap);
}
