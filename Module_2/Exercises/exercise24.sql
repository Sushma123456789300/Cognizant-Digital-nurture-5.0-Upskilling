USE event_portal;

SELECT 
    e.title,
    ROUND(AVG(TIMESTAMPDIFF(MINUTE, s.start_time, s.end_time)), 1) AS avg_duration_min
FROM Sessions s
JOIN Events e ON s.event_id = e.event_id
GROUP BY e.event_id, e.title
ORDER BY avg_duration_min DESC;