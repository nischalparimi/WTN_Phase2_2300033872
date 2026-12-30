CREATE TABLE event_outbox (
  event_id VARCHAR(64) NOT NULL,
  topic VARCHAR(128) NOT NULL,
  message_key VARCHAR(128) NOT NULL,
  event_type VARCHAR(255) NOT NULL,
  payload LONGTEXT NOT NULL,
  attempts INT NOT NULL DEFAULT 0,
  next_attempt_at TIMESTAMP(6) NOT NULL,
  created_at TIMESTAMP(6) NOT NULL,
  published_at TIMESTAMP(6) NULL,
  last_error VARCHAR(512) NULL,
  PRIMARY KEY (event_id),
  INDEX ix_event_outbox_pending (published_at, next_attempt_at, created_at)
);
