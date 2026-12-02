insert into director (id, name, surname, birth_date, nationality) values (nextval('director_seq') , 'Paolo', 'Sorrentino', '1970-05-31', 'Italiana');
insert into director (id, name, surname, birth_date, nationality) values (nextval('director_seq') , 'Dino', 'Risi', '1916-12-23', 'Italiana');
insert into director (id, name, surname, birth_date, nationality) values (nextval('director_seq') , 'Christopher', 'Nolan', '1970-07-30', 'Britannica');
insert into director (id, name, surname, birth_date, nationality) values (nextval('director_seq') , 'Giuseppe', 'Tornatore', '1956-05-27', 'Italiana');
insert into director (id, name, surname, birth_date, nationality) values (nextval('director_seq') , 'Wim', 'Wenders', '1945-08-14', 'Tedesca');

insert into users(id, username, password, role) values (nextval('users_seq'), 'admin', '$2a$10$z/hrvW06h1Q0BErrSzIOTOXamAn1ForPY8xu80GbmJxJgvxMC4lwi', 'ADMIN');
insert into users(id, username, password, role) values (nextval('users_seq'), 'mario', '$2a$10$VAU1kEjU3FZG2OPTKhIu7ezRtx.3YEMYB4cJo0hIaKk4QCKr7SWoy', 'USER');

insert into movie (id, title, year, duration, genre, director_id) values (nextval('movie_seq'), 'La grande bellezza' , 2013, 141, 'Drammatico', (select id from director where surname = 'Sorrentino'));
insert into movie (id, title, year, duration, genre, director_id) values (nextval('movie_seq'), 'Il sorpasso', 1962, 105, 'Commedia', (select id from director where surname = 'Risi'));
insert into movie (id, title, year, duration, genre, director_id) values (nextval('movie_seq'), 'Oppenheimer', 2023, 180, 'Biografico', (select id from director where surname = 'Nolan'));
insert into movie (id, title, year, duration, genre, director_id) values (nextval('movie_seq'), 'Nuovo Cinema Paradiso', 1988, 155, 'Drammatico', (select id from director where surname = 'Tornatore'));
insert into movie (id, title, year, duration, genre, director_id) values (nextval('movie_seq'), 'Perfect Days', 2023, 123, 'Drammatico', (select id from director where surname = 'Wenders'));

insert into review (id, rating, text, movie_id, author_id) values (nextval('review_seq'), 4, 'Interessante e toccante', (select id from movie where title = 'La grande bellezza') , (select id from users where username = 'mario'));
insert into review (id, rating, text, movie_id, author_id) values (nextval('review_seq'), 5, 'Colpito dalla sceneggiatura e dai dettagli', (select id from movie where title = 'Oppenheimer'), (select id from users where username = 'admin'));
insert into review (id, rating, text, movie_id, author_id) values (nextval('review_seq'), 1, 'Noioso', (select id from movie where title = 'Perfect Days'), (select id from users where username = 'mario'));

insert into festival (id, name, city, edition, start_date, end_date) values (nextval('festival_seq'), 'Mostra del Cinema di Venezia', 'Venezia', '82ª edizione', '2025-08-27', '2025-09-06');
insert into festival (id, name, city, edition, start_date, end_date) values (nextval('festival_seq'), 'Festival di Cannes', 'Cannes', '78ª edizione', '2025-05-13', '2025-05-24');
insert into festival (id, name, city, edition, start_date, end_date) values (nextval('festival_seq'), 'Berlinale', 'Berlino', '75ª edizione', '2025-02-13', '2025-02-23');

insert into room (id, name, capacity, festival_id) values (nextval('room_seq'), 'Sala Grande', 1000, (select id from festival where name = 'Mostra del Cinema di Venezia'));
insert into room (id, name, capacity, festival_id) values (nextval('room_seq'), 'Sala Darsena', 1400, (select id from festival where name = 'Mostra del Cinema di Venezia'));
insert into room (id, name, capacity, festival_id) values (nextval('room_seq'), 'Grand Théâtre Lumière', 2300, (select id from festival where name = 'Festival di Cannes'));
insert into room (id, name, capacity, festival_id) values (nextval('room_seq'), 'Salle Debussy', 1000, (select id from festival where name = 'Festival di Cannes'));
insert into room (id, name, capacity, festival_id) values (nextval('room_seq'), 'Berlinale Palast', 1600, (select id from festival where name = 'Berlinale'));

insert into festival_movie (festival_id, movie_id) values ((select id from festival where name = 'Mostra del Cinema di Venezia'), (select id from movie where title = 'Oppenheimer'));
insert into festival_movie (festival_id, movie_id) values ((select id from festival where name = 'Mostra del Cinema di Venezia'), (select id from movie where title = 'Nuovo Cinema Paradiso'));
insert into festival_movie (festival_id, movie_id) values ((select id from festival where name = 'Festival di Cannes'), (select id from movie where title = 'La grande bellezza'));
insert into festival_movie (festival_id, movie_id) values ((select id from festival where name = 'Festival di Cannes'), (select id from movie where title = 'Perfect Days'));
insert into festival_movie (festival_id, movie_id) values ((select id from festival where name = 'Festival di Cannes'), (select id from movie where title = 'Nuovo Cinema Paradiso'));
insert into festival_movie (festival_id, movie_id) values ((select id from festival where name = 'Berlinale'), (select id from movie where title = 'Il sorpasso'));

insert into screening (id, start_time, movie_id, room_id) values (nextval('screening_seq'), '2025-05-14 19:00:00', (select id from movie where title = 'La grande bellezza'), (select id from room where name = 'Grand Théâtre Lumière'));
insert into screening (id, start_time, movie_id, room_id) values (nextval('screening_seq'), '2025-05-15 21:30:00', (select id from movie where title = 'Perfect Days'), (select id from room where name = 'Salle Debussy'));
insert into screening (id, start_time, movie_id, room_id) values (nextval('screening_seq'), '2025-08-28 20:00:00', (select id from movie where title = 'Nuovo Cinema Paradiso'), (select id from room where name = 'Sala Grande'));
insert into screening (id, start_time, movie_id, room_id) values (nextval('screening_seq'), '2025-08-29 22:00:00', (select id from movie where title = 'Oppenheimer'), (select id from room where name = 'Sala Darsena'));
