CREATE TABLE players (

                         id BIGSERIAL PRIMARY KEY,

                         name VARCHAR(255) NOT NULL,

                         country VARCHAR(100),

                         age INTEGER,

                         ranking INTEGER,

                         elo_rating DOUBLE PRECISION,

                         dominant_hand VARCHAR(50)

);


CREATE INDEX idx_player_ranking
    ON players(ranking);



CREATE TABLE tournaments (

                             id BIGSERIAL PRIMARY KEY,

                             name VARCHAR(255) NOT NULL,

                             country VARCHAR(100),

                             surface VARCHAR(50)

);



CREATE TABLE matches (

                         id BIGSERIAL PRIMARY KEY,

                         player_a_id BIGINT NOT NULL,

                         player_b_id BIGINT NOT NULL,

                         tournament_id BIGINT NOT NULL,

                         winner_id BIGINT,

                         date DATE,

                         score VARCHAR(50),


                         CONSTRAINT fk_match_player_a
                             FOREIGN KEY(player_a_id)
                                 REFERENCES players(id),


                         CONSTRAINT fk_match_player_b
                             FOREIGN KEY(player_b_id)
                                 REFERENCES players(id),


                         CONSTRAINT fk_match_tournament
                             FOREIGN KEY(tournament_id)
                                 REFERENCES tournaments(id),


                         CONSTRAINT fk_match_winner
                             FOREIGN KEY(winner_id)
                                 REFERENCES players(id)

);


CREATE INDEX idx_match_date
    ON matches(date);



CREATE TABLE player_statistics (

                                   id BIGSERIAL PRIMARY KEY,

                                   player_id BIGINT NOT NULL UNIQUE,

                                   matches_played INTEGER,

                                   wins INTEGER,

                                   losses INTEGER,

                                   aces INTEGER,

                                   first_serve_percentage DOUBLE PRECISION,

                                   break_points_saved INTEGER,


                                   FOREIGN KEY(player_id)
                                       REFERENCES players(id)

);



CREATE TABLE odds (

                      id BIGSERIAL PRIMARY KEY,

                      match_id BIGINT NOT NULL,

                      bookmaker VARCHAR(100),

                      player_id BIGINT NOT NULL,

                      decimal_odd DOUBLE PRECISION,

                      timestamp TIMESTAMP,


                      FOREIGN KEY(match_id)
                          REFERENCES matches(id),


                      FOREIGN KEY(player_id)
                          REFERENCES players(id)

);



CREATE INDEX idx_odds_match
    ON odds(match_id);



CREATE TABLE ranking_history (

                                 id BIGSERIAL PRIMARY KEY,

                                 player_id BIGINT NOT NULL,

                                 ranking INTEGER,

                                 date DATE,


                                 FOREIGN KEY(player_id)
                                     REFERENCES players(id)

);



CREATE INDEX idx_ranking_player
    ON ranking_history(player_id);



CREATE TABLE predictions (

                             id BIGSERIAL PRIMARY KEY,

                             match_id BIGINT UNIQUE NOT NULL,

                             probability_a DOUBLE PRECISION,

                             probability_b DOUBLE PRECISION,

                             confidence DOUBLE PRECISION,

                             risk VARCHAR(50),


                             FOREIGN KEY(match_id)
                                 REFERENCES matches(id)

);