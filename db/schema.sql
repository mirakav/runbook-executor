CREATE TABLE runbooks (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    description VARCHAR(255),
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
);

CREATE TABLE runbook_steps (
    id SERIAL PRIMARY KEY,
    runbook_id INT NOT NULL REFERENCES runbooks(id),
    position INT NOT NULL,
    step_name VARCHAR(50) NOT NULL,
    UNIQUE (runbook_id, position)
);

CREATE TABLE runs (
    id SERIAL PRIMARY KEY,
    runbook_id INT NOT NULL REFERENCES runbooks(id),
    status VARCHAR(10) NOT NULL CHECK (status IN ('RUNNING', 'SUCCESS', 'FAILED')),
    started_at TIMESTAMP NOT NULL DEFAULT NOW(),
    finished_at TIMESTAMP
);

CREATE TABLE step_results (
    id SERIAL PRIMARY KEY,
    run_id INT NOT NULL REFERENCES runs(id),
    position INT NOT NULL,
    step_name VARCHAR(50) NOT NULL,
    exit_code INT,
    output TEXT,
    status VARCHAR(10) NOT NULL CHECK (status IN ('SUCCESS', 'FAILED', 'TIMEOUT'))
);
