package com.example.partiel.db;

// Constantes pour le schéma de base de données
public interface DatabaseDescriptor {

    // Noms des tables
    interface Tables {
        String TEAM = "T_TEAM";
        String PLAYER = "T_PLAYER";
        String STADIUM = "T_STADIUM";
        String COMPETITION = "T_COMPETITION";
        String TEAM_COMPETITION = "T_TEAM_COMPETITION";
    }

    // Noms des séquences
    interface Sequences {
        String TEAM = "SEQ_TEAM";
        String PLAYER = "SEQ_PLAYER";
        String STADIUM = "SEQ_STADIUM";
        String COMPETITION = "SEQ_COMPETITION";
    }

    // Colonnes pour Team
    interface TeamColumns {
        String ID = "TEAM_ID";
        String NAME = "NAME";
        String COUNTRY = "COUNTRY";
        String DESCRIPTION = "DESCRIPTION";
        String CREATION_DATE = "CREATION_DATE";
        String LAST_MODIFIED = "LAST_MODIFIED";
        String STADIUM_ID = "STADIUM_ID";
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

    interface StadiumColumns {
        String ID = "STADIUM_ID";
        String NAME = "NAME";
        String CAPACITY = "CAPACITY";
    }
    
    interface CompetitionColumns {
        String ID = "COMPETITION_ID";
        String NAME = "NAME";
    }
    
    interface TeamCompetitionColumns {
        String TEAM_ID = "TEAM_ID";
        String COMPETITION_ID = "COMPETITION_ID";
    }
}