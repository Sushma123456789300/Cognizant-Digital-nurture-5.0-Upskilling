USE event_portal;

SELECT DISTINCT
    e.event_id,
    e.title,
    e.city,
    e.status
FROM Registrations r
JOIN Events e    ON r.event_id = e.event_id
LEFT JOIN Feedback f ON e.event_id = f.event_id
WHERE f.feedback_id IS NULL;