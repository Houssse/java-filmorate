# java-filmorate
Template repository for Filmorate project.

## Схема БД

## Таблицы

### user
- id (PK, autoincrement)
- name (TEXT, not null)
- login (TEXT, not null, unique)
- email (TEXT, not null)
- birthday (DATE, not null)

### friends (связь M:M)
- user_id (PK, FK → user.id)
- friend_id (PK, FK → user.id)
- confirmation (BOOLEAN, not null)

### film
- id (PK, autoincrement)
- name (TEXT, not null)
- description (TEXT, not null)
- release_date (DATE, not null)
- duration (INTEGER, not null)
- mpa_id (FK → mpa.id)

### mpa (справочник рейтингов)
- id (PK, not null)
- name (TEXT, not null)

### genre
- id (PK, autoincrement)
- name (TEXT, not null)

### film_genre (связь M:M)
- film_id (PK, FK → film.id)
- genre_id (PK, FK → genre.id)

### likes (связь M:M)
- user_id (PK, FK → user.id)
- film_id (PK, FK → film.id)

## Связи
- user → friends (user_id)
- user → friends (friend_id)
- user → likes
- film → likes
- film → film_genre
- genre → film_genre
- film → mpa

## Database Diagram

```mermaid
erDiagram
	user ||--o{ friends : references
	user ||--o{ friends : references
	film ||--o{ film_genre : references
	genre ||--o{ film_genre : references
	user ||--o{ likes : references
	film ||--o{ likes : references
	mpa ||--o{ film : references

	user {
		INTEGER id
		TEXT name
		TEXT login
		TEXT email
		DATE birthday
	}

	friends {
		INTEGER user_id
		INTEGER friend_id
		BOOLEAN confirmation
	}

	film {
		INTEGER id
		TEXT name
		TEXT description
		DATE release_date
		INTEGER duration
		INTEGER mpa_id
	}

	mpa {
		INTEGER id
		TEXT name
	}

	genre {
		INTEGER id
		TEXT name
	}

	film_genre {
		INTEGER film_id
		INTEGER genre_id
	}

	likes {
		INTEGER user_id
		INTEGER film_id
	}
```
![Diagram.png](Diagram.png)