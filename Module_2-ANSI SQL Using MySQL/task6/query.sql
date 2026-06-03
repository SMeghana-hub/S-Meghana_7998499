-- Exercise 6: Event Resource Summary
-- Generate a report showing the number of resources (PDFs, images, links) uploaded for each event.
SELECT e.event_id,
    e.title,
    COUNT(r.resource_id) AS total_resources
FROM Events e
    LEFT JOIN Resources r ON e.event_id = r.event_id
GROUP BY e.event_id,
    e.title;

    