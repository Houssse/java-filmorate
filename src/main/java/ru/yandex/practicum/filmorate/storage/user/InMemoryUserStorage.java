package ru.yandex.practicum.filmorate.storage.user;

import org.springframework.stereotype.Component;
import ru.yandex.practicum.filmorate.model.User;

import java.util.*;
import java.util.stream.Collectors;

@Component("inMemoryUserStorage")
public class InMemoryUserStorage implements UserStorage {
    Map<Long, User> users = new HashMap<Long, User>();

    Map<Long, Map<Long, Boolean>> friends = new HashMap<>();

    @Override
    public Collection<User> getAllUsers() {
        return users.values();
    }

    @Override
    public void create(User user) {
        users.put(user.getId(), user);
    }

    @Override
    public void update(User user) {
        users.put(user.getId(), user);
    }

    @Override
    public void allDeleteUsers() {
        users.clear();
    }

    @Override
    public User getById(Long id) {
        return users.get(id);
    }

    @Override
    public boolean emailExists(String email) {
        return users.values().stream().anyMatch(user -> user.getEmail().equals(email));
    }

    @Override
    public Collection<User> getAllFriends(Long id) {
        return friends.getOrDefault(id, Collections.emptyMap())
                .entrySet().stream()
                .filter(Map.Entry::getValue)
                .map(Map.Entry::getKey)
                .map(users::get)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    @Override
    public void addFriend(long userId, long friendId) {
        friends.computeIfAbsent(userId, k -> new HashMap<>()).put(friendId, false);
        friends.computeIfAbsent(friendId, k -> new HashMap<>()).put(userId, false);
    }

    @Override
    public void deleteFriend(long userId, long friendId) {
        friends.computeIfAbsent(userId, k -> new HashMap<>()).remove(friendId);
        friends.computeIfAbsent(friendId, k -> new HashMap<>()).remove(userId);
    }

    @Override
    public Collection<User> getCommonFriends(long userId, long otherId) {
        Map<Long, Boolean> userFriend = friends.getOrDefault(userId, Collections.emptyMap());
        Map<Long, Boolean> otherFriend = friends.getOrDefault(otherId, Collections.emptyMap());

        Set<Long> commonFriendIds = new HashSet<>(userFriend.keySet());
        commonFriendIds.retainAll(otherFriend.keySet());

        return commonFriendIds.stream()
                .map(users::get)
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }

    @Override
    public Long getNextId() {
        long currentMaxId = users.keySet()
                .stream()
                .mapToLong(id -> id)
                .max()
                .orElse(0L);
        return ++currentMaxId;
    }
}
