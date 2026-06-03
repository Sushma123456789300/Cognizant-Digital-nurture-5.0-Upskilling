USE event_portal;

SELECT 
    a.session_id AS session1_id,
    a.title      AS session1_title,
    a.start_time AS session1_start,
    a.end_time   AS session1_end,
    b.session_id AS session2_id,
    b.title      AS session2_title,
    b.start_time AS session2_start,
    b.end_time   AS session2_end
FROM Sessions a
JOIN Sessions b
  ON  a.event_id   = b.event_id
  AND a.session_id < b.session_id
  AND a.start_time < b.end_time
  AND a.end_time   > b.start_time;