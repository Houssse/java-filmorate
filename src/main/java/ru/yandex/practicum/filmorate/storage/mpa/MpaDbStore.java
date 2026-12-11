package ru.yandex.practicum.filmorate.storage.mpa;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import ru.yandex.practicum.filmorate.mapper.MpaRowMapper;
import ru.yandex.practicum.filmorate.model.Mpa;

import java.util.Collection;
import java.util.List;


@Component("mpaDbStore")
public class MpaDbStore implements MpaStore {
    JdbcTemplate jdbcTemplate;

    public MpaDbStore(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Collection<Mpa> getAllMpa() {
        String sql = "SELECT * FROM mpa";

        return jdbcTemplate.query(sql, new MpaRowMapper());
    }

    @Override
    public Mpa getMapById(Integer idMap) {
        String sql = "SELECT * FROM mpa WHERE id = ?";

        List<Mpa> mpa = jdbcTemplate.query(sql, new MpaRowMapper(), idMap);
        return mpa.isEmpty() ? null : mpa.getFirst();
    }
}
