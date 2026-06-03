USE event_portal;

CREATE TABLE Feedback (
  feedback_id   INT  PRIMARY KEY AUTO_INCREMENT,
  user_id       INT  NOT NULL,
  event_id      INT  NOT NULL,
  rating        INT  CHECK (rating BETWEEN 1 AND 5),
  comments      TEXT,
  feedback_date DATE NOT NULL,
  CONSTRAINT fk_fb_user
    FOREIGN KEY (user_id)  REFERENCES Users(user_id),
  CONSTRAINT fk_fb_event
    FOREIGN KEY (event_id) REFERENCES Events(event_id)
);

INSERT INTO Feedback (user_id, event_id, rating, comments, feedback_date) VALUES
  (3, 2, 4, 'Great insights!',   '2025-05-16'),
  (4, 2, 5, 'Very informative.', '2025-05-16'),
  (2, 1, 3, 'Could be better.',  '2025-06-11');

SELECT * FROM Feedback;