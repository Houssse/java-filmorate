package ru.yandex.practicum.filmorate.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import ru.yandex.practicum.filmorate.exception.NotFoundException;
import ru.yandex.practicum.filmorate.model.Mpa;
import ru.yandex.practicum.filmorate.storage.mpa.MpaDbStore;

import java.util.Collection;

@Service
public class MpaService {
    private final MpaDbStore mpaDbStore;

    public MpaService(@Qualifier("mpaDbStore") MpaDbStore mpaDbStore) {
        this.mpaDbStore = mpaDbStore;
    }

    public Collection<Mpa> getAllMpa() {
        return mpaDbStore.getAllMpa();
    }

    public Mpa findMpaById(Integer id) {
        if (mpaDbStore.getMapById(id) == null) {
            throw new NotFoundException("Mpa not found");
        }
        return mpaDbStore.getMapById(id);
    }
}
