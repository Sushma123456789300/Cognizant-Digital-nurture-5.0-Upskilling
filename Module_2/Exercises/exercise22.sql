USE event_portal;

SELECT 
    u.full_name,
    e.title      AS event_name,
    COUNT(r.registration_id) AS reg_count
FROM Registrations r
JOIN Users u  ON r.user_id  = u.user_id
JOIN Events e ON r.event_id = e.event_id
GROUP BY r.user_id, r.event_id, u.full_name, e.title
HAVING COUNT(r.registration_id) > 1;
