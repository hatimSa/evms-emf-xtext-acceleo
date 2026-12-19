-- ============================================================
-- Base de donnees EVMS : FSA Agadir - Centre d'Excellence IT
-- Script genere par Acceleo a partir du modele EVMS
-- ============================================================

DROP TABLE IF EXISTS lieu, inscription, participant, evenement, enseignant CASCADE;

CREATE TABLE enseignant (
    id INTEGER PRIMARY KEY,
    nom VARCHAR(255),
    prenom VARCHAR(255),
    email VARCHAR(255)
);

CREATE TABLE evenement (
    id INTEGER PRIMARY KEY,
    titre VARCHAR(255),
    description VARCHAR(255),
    date_debut TIMESTAMP,
    date_fin TIMESTAMP,
    enseignant_id INTEGER NOT NULL,
    lieu_id INTEGER NOT NULL,
    CONSTRAINT ck_evenement_dates CHECK (date_fin >= date_debut)
);

CREATE TABLE participant (
    id INTEGER PRIMARY KEY,
    nom VARCHAR(255),
    prenom VARCHAR(255),
    email VARCHAR(255)
);

CREATE TABLE inscription (
    id INTEGER PRIMARY KEY,
    date_inscription TIMESTAMP,
    statut VARCHAR(255),
    evenement_id INTEGER NOT NULL,
    participant_id INTEGER NOT NULL,
    CONSTRAINT uq_inscription UNIQUE (evenement_id, participant_id)
);

CREATE TABLE lieu (
    id INTEGER PRIMARY KEY,
    nom VARCHAR(255),
    adresse VARCHAR(255),
    capacite INTEGER,
    CONSTRAINT ck_lieu_capacite CHECK (capacite > 0)
);

-- ---------- Donnees ----------
INSERT INTO enseignant (id, nom, prenom, email) VALUES (1, 'Alaoui', 'Karim', 'k.alaoui@uiz.ac.ma');
INSERT INTO enseignant (id, nom, prenom, email) VALUES (2, 'Bennani', 'Salma', 's.bennani@uiz.ac.ma');
INSERT INTO enseignant (id, nom, prenom, email) VALUES (407, 'Ait Lahcen', 'Yassine', 'y.aitlahcen@uiz.ac.ma');
INSERT INTO evenement (id, titre, description, date_debut, date_fin, enseignant_id, lieu_id) VALUES (201, 'Conference IDM', 'Introduction a l''ingenierie dirigee par les modeles', '2027-01-20 09:00:00', '2027-01-20 12:00:00', 1, 101);
INSERT INTO evenement (id, titre, description, date_debut, date_fin, enseignant_id, lieu_id) VALUES (202, 'Atelier Xtext', 'Creation d''un DSL avec Xtext', '2027-01-27 14:00:00', '2027-01-27 17:00:00', 2, 102);
INSERT INTO participant (id, nom, prenom, email) VALUES (301, 'Tazi', 'Yassine', 'y.tazi@etu.uiz.ac.ma');
INSERT INTO participant (id, nom, prenom, email) VALUES (302, 'Idrissi', 'Nora', 'n.idrissi@etu.uiz.ac.ma');
INSERT INTO participant (id, nom, prenom, email) VALUES (303, 'Ouali', 'Amine', 'a.ouali@etu.uiz.ac.ma');
INSERT INTO participant (id, nom, prenom, email) VALUES (406, 'Salhi', 'Hatim', 'h.salhi@edu.uiz.ac.ma');
INSERT INTO participant (id, nom, prenom, email) VALUES (410, 'Imane', 'Imane', 'i.imane@edu.uiz.ac.ma');
INSERT INTO inscription (id, date_inscription, statut, evenement_id, participant_id) VALUES (401, '2027-01-05 10:00:00', 'CONFIRMEE', 201, 301);
INSERT INTO inscription (id, date_inscription, statut, evenement_id, participant_id) VALUES (402, '2027-01-05 10:00:00', 'CONFIRMEE', 201, 302);
INSERT INTO inscription (id, date_inscription, statut, evenement_id, participant_id) VALUES (403, '2027-01-05 10:00:00', 'EN_ATTENTE', 201, 303);
INSERT INTO inscription (id, date_inscription, statut, evenement_id, participant_id) VALUES (404, '2027-01-05 10:00:00', 'CONFIRMEE', 202, 301);
INSERT INTO inscription (id, date_inscription, statut, evenement_id, participant_id) VALUES (405, '2027-01-05 10:00:00', 'ANNULEE', 202, 303);
INSERT INTO inscription (id, date_inscription, statut, evenement_id, participant_id) VALUES (409, '2026-12-19 00:02:00', 'CONFIRMEE', 202, 406);
INSERT INTO lieu (id, nom, adresse, capacite) VALUES (101, 'Amphi A', 'Faculte des Sciences, Agadir', 200);
INSERT INTO lieu (id, nom, adresse, capacite) VALUES (102, 'Salle TP 3', 'Centre d''Excellence IT, Agadir', 30);
INSERT INTO lieu (id, nom, adresse, capacite) VALUES (408, 'Salle 3 Bloc C', 'Faculté des Sciences, Agadir', 120);

-- ---------- Cles etrangeres ----------
ALTER TABLE evenement ADD CONSTRAINT fk_evenement_enseignant FOREIGN KEY (enseignant_id) REFERENCES enseignant(id);
ALTER TABLE evenement ADD CONSTRAINT fk_evenement_lieu FOREIGN KEY (lieu_id) REFERENCES lieu(id);
ALTER TABLE inscription ADD CONSTRAINT fk_inscription_evenement FOREIGN KEY (evenement_id) REFERENCES evenement(id);
ALTER TABLE inscription ADD CONSTRAINT fk_inscription_participant FOREIGN KEY (participant_id) REFERENCES participant(id);
