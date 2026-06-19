INSERT INTO user_profile (firstname, lastname, address, profile_img_url, profile_status)
VALUES ( 'Admin', 'User', 'Admin Street 1', NULL, 'UNVERIFIED'),
       ( 'Anna', 'Müller', 'Berlin 12', NULL, 'UNVERIFIED'),
       ( 'James', 'Bond', 'London HQ', NULL, 'UNVERIFIED');

-- Initial data for account table
-- Passwords are Bcrypt hashes of the password 'pizza'.
INSERT INTO account (firstname, lastname, username, password_hash, email, role, profile_id)
VALUES ('Admin', 'User', 'admin', '$2y$05$1zMf9eQgDCWqewuTi0J6ze325QbprMBdmvROTwJ8dXqseRJy6hKwu', 'admin@example.com',
        'USER', 1),
       ('Anna', 'Müller', 'anna', '$2y$05$1zMf9eQgDCWqewuTi0J6ze325QbprMBdmvROTwJ8dXqseRJy6hKwu', 'anna@example.com',
        'USER', 2),
       ('James', 'Bond', 'james', '$2y$05$1zMf9eQgDCWqewuTi0J6ze325QbprMBdmvROTwJ8dXqseRJy6hKwu', 'james@example.com',
        'USER', 3);

INSERT INTO groups ( name, owner_id)
VALUES ( 'Family', 1),
       ( 'Friends', 2);

INSERT INTO media ( media, group_id)
VALUES ( 'family_photo.jpg', 1),
       ( 'vacation_video.mp4', 1),
       ( 'party_photo.png', 2);

INSERT INTO members_groups (group_id, member_id)
VALUES (1, 1),
       (1, 2),
       (1, 3),
       (2, 2),
       (2, 3);

/* MIT COPILOT Genertiert*/
INSERT INTO user_profile (id, firstname, lastname, profile_status)
VALUES (4, 'Coach', 'System', 'ACTIVE');

INSERT INTO account (id, firstname, lastname, username, password_hash, email, role, profile_id)
VALUES (4, 'Coach', 'System', 'coach', '$2y$05$1zMf9eQgDCWqewuTi0J6ze325QbprMBdmvROTwJ8dXqseRJy6hKwu', 'coach@media.de', 'ROLE_COACH', 4);

-- DEVELOPER Benutzer hinzufügen /* MIT COPILOT Genertiert*/
INSERT INTO user_profile (id, firstname, lastname, address, profile_status)
VALUES (5, 'Developer', 'System', 'API Lane 1', 'ACTIVE');

INSERT INTO account (id, firstname, lastname, username, password_hash, email, role, profile_id)
VALUES (5, 'Developer', 'System', 'developer', '$2a$10$SlVZcQ7l24U5VZLfHd6xMuXJ8lMjlQzYJU6FG5H8Jk3P5L9mQqWlS', 'developer@mediahub.ch', 'ROLE_DEVELOPER', 5);
