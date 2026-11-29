package com.example.partiel.db;

// Constantes pour le schéma de base de données
public interface DatabaseDescriptor {

    // Noms des tables
    interface Tables {
        String TEAM = "T_TEAM";
        String PLAYER = "T_PLAYER";
    }

    // Noms des séquences
    interface Sequences {
        String TEAM = "SEQ_TEAM";
        String PLAYER = "SEQ_PLAYER";
    }

    // Colonnes pour Team
    interface TeamColumns {
        String ID = "TEAM_ID";
        String NAME = "NAME";
        String COUNTRY = "COUNTRY";
        String DESCRIPTION = "DESCRIPTION";
        String CREATION_DATE = "CREATION_DATE";
        String LAST_MODIFIED = "LAST_MODIFIED";
    }

    // Colonnes pour Player
    interface PlayerColumns {
        String ID = "PLAYER_ID";
        String NAME = "NAME";
        String COUNTRY = "COUNTRY";
        String POSITION = "POSITION";
        String CREATION_DATE = "CREATION_DATE";
        String LAST_MODIFIED = "LAST_MODIFIED";
        String TEAM_ID = "TEAM_ID";
    }
}