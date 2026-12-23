CREATE TABLE event_publication (
    id UUID PRIMARY KEY,
    publication_date TIMESTAMP WITH TIME ZONE NOT NULL,
    listener_id VARCHAR(512) NOT NULL,
    serialized_event TEXT NOT NULL,
    event_type VARCHAR(512) NOT NULL,
    completion_date TIMESTAMP WITH TIME ZONE,
    last_resubmission_date TIMESTAMP WITH TIME ZONE,
    completion_attempts INTEGER NOT NULL,
    status VARCHAR(20)
);

CREATE INDEX idx_event_publication_by_completion_date ON event_publication (completion_date);
CREATE INDEX idx_event_publication_by_listener_id_and_serialized_event ON event_publication (listener_id, serialized_event);
