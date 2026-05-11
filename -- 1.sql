-- 1. Table ADMIN
CREATE TABLE admin(
    id_admin NUMBER PRIMARY KEY,
    username VARCHAR2(50) UNIQUE,
    password VARCHAR2(50)
);

-- 2. Table PROFESSEUR
CREATE TABLE professeur(
    id_prof NUMBER PRIMARY KEY,
    nom VARCHAR2(100),
    email VARCHAR2(100),
    niveau VARCHAR2(50),
    username VARCHAR2(50) UNIQUE,
    password VARCHAR2(50)
);

-- 3. Table ETUDIANT
CREATE TABLE etudiant(
    id_etudiant NUMBER PRIMARY KEY,
    nom VARCHAR2(100),
    niveau VARCHAR2(50),
    username VARCHAR2(50) UNIQUE,
    password VARCHAR2(50)
);

-- 4. Table NOTE
CREATE TABLE note(
    id_note NUMBER PRIMARY KEY,
    id_etudiant NUMBER,
    id_prof NUMBER,
    module VARCHAR2(100),
    note NUMBER(4,2),
    remarque VARCHAR2(200),
    FOREIGN KEY (id_etudiant) REFERENCES etudiant(id_etudiant),
    FOREIGN KEY (id_prof) REFERENCES professeur(id_prof)
);

-- 5. Table RECLAMATION
CREATE TABLE reclamation(
    id_reclamation NUMBER PRIMARY KEY,
    id_etudiant NUMBER,
    id_note NUMBER,
    message VARCHAR2(300),
    etat VARCHAR2(50) DEFAULT 'EN_ATTENTE',
    FOREIGN KEY (id_etudiant) REFERENCES etudiant(id_etudiant),
    FOREIGN KEY (id_note) REFERENCES note(id_note)
);

-- 6. Nzidou chi comptes bach ntiestiw l-Login f Java
INSERT INTO admin (id_admin, username, password) VALUES (1, 'admin', 'admin123');
INSERT INTO professeur (id_prof, nom, email, niveau, username, password) VALUES (1, 'Hassan', 'hassan@ecole.ma', '1A', 'prof_hassan', 'prof123');
INSERT INTO etudiant (id_etudiant, nom, niveau, username, password) VALUES (1, 'Karim', '1A', 'etud_karim', 'etudiant123');

-- 7. N-sauvegardiw l-khedma f Oracle
COMMIT;

DROP TABLE reclamation CASCADE CONSTRAINTS;
DROP TABLE note CASCADE CONSTRAINTS;
DROP TABLE etudiant CASCADE CONSTRAINTS;
DROP TABLE professeur CASCADE CONSTRAINTS;
DROP TABLE admin CASCADE CONSTRAINTS;

CREATE TABLE admin(
    id_admin NUMBER PRIMARY KEY,
    username VARCHAR2(50) UNIQUE,
    password VARCHAR2(50)
);

CREATE TABLE professeur(
    id_prof NUMBER PRIMARY KEY,
    nom VARCHAR2(100),
    email VARCHAR2(100),
    niveau VARCHAR2(50),
    username VARCHAR2(50) UNIQUE,
    password VARCHAR2(50)
);

CREATE TABLE etudiant(
    id_etudiant NUMBER PRIMARY KEY,
    nom VARCHAR2(100),
    niveau VARCHAR2(50),
    username VARCHAR2(50) UNIQUE,
    password VARCHAR2(50)
);

CREATE TABLE note(
    id_note NUMBER PRIMARY KEY,
    id_etudiant NUMBER,
    id_prof NUMBER,
    module VARCHAR2(100),
    note NUMBER(4,2),
    remarque VARCHAR2(200),
    CONSTRAINT fk_note_etud FOREIGN KEY (id_etudiant) REFERENCES etudiant(id_etudiant),
    CONSTRAINT fk_note_prof FOREIGN KEY (id_prof) REFERENCES professeur(id_prof)
);

CREATE TABLE reclamation(
    id_reclamation NUMBER PRIMARY KEY,
    id_etudiant NUMBER,
    id_note NUMBER,
    message VARCHAR2(300),
    etat VARCHAR2(50) DEFAULT 'EN_ATTENTE',
    CONSTRAINT fk_rec_etud FOREIGN KEY (id_etudiant) REFERENCES etudiant(id_etudiant),
    CONSTRAINT fk_rec_note FOREIGN KEY (id_note) REFERENCES note(id_note)
);

-- 3. NZIDOU LES COMPTES BACH N-TIESTIW F JAVA
INSERT INTO admin (id_admin, username, password) VALUES (1, 'admin', 'admin123');
INSERT INTO professeur (id_prof, nom, email, niveau, username, password) VALUES (1, 'Hassan', 'hassan@ecole.ma', '1A', 'prof_hassan', 'prof123');
INSERT INTO etudiant (id_etudiant, nom, niveau, username, password) VALUES (1, 'Karim', '1A', 'etud_karim', 'etudiant123');

COMMIT;

INSERT INTO professeur (id_prof, nom, email, niveau, username, password) 
VALUES (2, 'Alami', 'alami@mail.com', '1A', 'prof1', '123456');

COMMIT;