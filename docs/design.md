# Design notes

## What this project is
A runbook is a named list of steps for handling a problem (for example, "disk is full").
This API runs runbooks and records what happened.

## Security rules (these come first)
1. The API never runs text sent by a client. It only runs steps from a fixed allowlist in the code.
2. A request can only choose a step by its name. It cannot supply a command or arguments.
3. Every step has a timeout.
4. The first steps are read-only (for example, show disk space).
5. Every endpoint needs authentication.
6. Secrets (passwords, tokens) never go in the repository.

## First version
- Runbooks are stored in PostgreSQL
- Running a runbook executes its steps in order
- If a step fails, the run stops and is marked failed
- Every run and every step result is saved
