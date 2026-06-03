USE event_portal;

CREATE TABLE Registrations (
  registration_id   INT  PRIMARY KEY AUTO_INCREMENT,
  user_id           INT  NOT NULL,
  event_id          INT  NOT NULL,
  registration_date DATE NOT NULL,
  CONSTRAINT fk_reg_user
    FOREIGN KEY (user_id)  REFERENCES Users(user_id),
  CONSTRAINT fk_reg_event
    FOREIGN KEY (event_id) REFERENCES Events(event_id)
);

INSERT INTO Registrations (user_id, event_id, registration_date) VALUES
  (1, 1, '2025-05-01'),
  (2, 1, '2025-05-02'),
  (3, 2, '2025-04-30'),
  (4, 2, '2025-04-28'),
  (5, 3, '2025-06-15');

SELECT * FROM Registrations;