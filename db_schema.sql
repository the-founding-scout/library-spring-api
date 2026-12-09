CREATE
DATABASE bibliotheque;

USE
bibliotheque;

CREATE TABLE client
(
    id     INT PRIMARY KEY AUTO_INCREMENT NOT NULL,
    nom    VARCHAR(60)  NOT NULL,
    prenom VARCHAR(60)  NOT NULL,
    email  VARCHAR(230) NOT NULL UNIQUE
);

CREATE TABLE auteur
(
    id         INT PRIMARY KEY AUTO_INCREMENT NOT NULL,
    nom        VARCHAR(60) NOT NULL,
    prenom     VARCHAR(60) NOT NULL,
    biographie TEXT DEFAULT NULL
);

CREATE TABLE categorie
(
    id          INT PRIMARY KEY AUTO_INCREMENT NOT NULL,
    nom         VARCHAR(50) NOT NULL,
    description TEXT        NOT NULL
);

CREATE TABLE livre
(
    id                INT PRIMARY KEY AUTO_INCREMENT NOT NULL,
    titre             VARCHAR(250) NOT NULL,
    isbn              VARCHAR(20)  NOT NULL UNIQUE,
    annee_publication INT          NOT NULL,
    auteur_id         INT          NOT NULL,

    CONSTRAINT fk_auteur_id
        FOREIGN KEY (auteur_id)
            REFERENCES auteur (id)
            ON DELETE CASCADE
            ON UPDATE CASCADE
);


CREATE TABLE emprunt
(
    id                 INT PRIMARY KEY AUTO_INCREMENT NOT NULL,
    date_emprunt       DATE NOT NULL,
    date_retour_prevue DATE NOT NULL,
    date_retour        DATE DEFAULT NULL,
    livre_id           INT  NOT NULL,
    client_id          INT  NOT NULL,

    CONSTRAINT fk_livre_id
        FOREIGN KEY (livre_id)
            REFERENCES livre (id)
            ON DELETE CASCADE
            ON UPDATE CASCADE,

    CONSTRAINT fk_client_id
        FOREIGN KEY (client_id)
            REFERENCES client (id)
            ON DELETE CASCADE
            ON UPDATE CASCADE
);

CREATE TABLE livre_categorie
(
    livre_id     INT NOT NULL,
    categorie_id INT NOT NULL,

    PRIMARY KEY (livre_id, categorie_id),

    CONSTRAINT pk_livre_id
        FOREIGN KEY (livre_id)
            REFERENCES livre (id)
            ON DELETE CASCADE
            ON UPDATE CASCADE,

    CONSTRAINT pk_categorie_id
        FOREIGN KEY (categorie_id)
            REFERENCES categorie (id)
            ON DELETE CASCADE
            ON UPDATE CASCADE
);