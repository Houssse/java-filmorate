package ru.yandex.practicum.filmorate.storage.user;

import ru.yandex.practicum.filmorate.model.User;

import java.util.Collection;

public interface UserStorage {
    Collection<User> getAllUsers();

    void create(User user);

    void update(User user);

    void allDeleteUsers();

    boolean emailExists(String email);

    Long getNextId();

    User getById(Long id);

    Collection<User> getAllFriends(Long id);

    void addFriend(long userId, long friendId);

    void deleteFriend(long userId, long friendId);

    Collection<User> getCommonFriends(long userId, long otherId);
}
