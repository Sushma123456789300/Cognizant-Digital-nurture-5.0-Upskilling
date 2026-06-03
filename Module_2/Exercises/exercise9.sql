USE event_portal;

SELECT 
    u.full_name  AS organizer,
    e.status,
    COUNT(e.event_id) AS event_count
FROM Events e
JOIN Users u ON e.organizer_id = u.user_id
GROUP BY u.user_id, u.full_name, e.status
ORDER BY organizer;