
CREATE TABLE users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(15) UNIQUE NOT NULL
);

CREATE TABLE workouts (
    id SERIAL PRIMARY KEY,
    user_id INTEGER NOT NULL,
    lift_weight INT,
    lift_reps INT,
    workout_date TIMESTAMPTZ NOT NULL,
    rep_range VARCHAR(10),
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE exercise (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) UNIQUE NOT NULL,
    category VARCHAR(10) CHECK (category IN ('PUSH', 'PULL', 'LEGS', 'CORE', 'ARMS'))

);

CREATE TABLE userweight (
    id INTEGER NOT NULL REFERENCES users(id) PRIMARY KEY,
    uweight DECIMAL(10, 2),
    tstamp TIMESTAMPTZ NOT NULL
);

CREATE TABLE userheight (
    id INTEGER NOT NULL REFERENCES users(id) PRIMARY KEY,
    uheight INT,
    tstamp TIMESTAMPTZ NOT NULL
);