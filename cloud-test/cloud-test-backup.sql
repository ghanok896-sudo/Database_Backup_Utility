-- Database Backup Utility
-- AWS S3 Cloud Storage Test

CREATE TABLE cloud_test (
    id INT PRIMARY KEY,
    name VARCHAR(100)
);

INSERT INTO cloud_test
VALUES
(1, 'S3 Test');
