-- Для тех, у кого база library уже создана в работе №1:
-- добавляет только таблицу журнала.
-- Запуск:  psql -U postgres -d library -f sql/add_change_log.sql

CREATE TABLE change_log (
    id           SERIAL PRIMARY KEY,
    change_type  VARCHAR(10) NOT NULL,
    entity_class VARCHAR(50) NOT NULL,
    entity_id    INTEGER,
    details      TEXT,
    created_at   TIMESTAMP NOT NULL DEFAULT NOW()
);
