DROP TABLE IF EXISTS applications;
DROP TABLE IF EXISTS jobs;
DROP TABLE IF EXISTS users;

CREATE TABLE users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,
    skills VARCHAR(500),
    experience VARCHAR(255),
    location VARCHAR(100),
    resume_path VARCHAR(255)
);

CREATE TABLE jobs (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(150) NOT NULL,
    description VARCHAR(2000) NOT NULL,
    skills VARCHAR(500) NOT NULL,
    category VARCHAR(100),
    salary DECIMAL(12,2),
    location VARCHAR(100) NOT NULL,
    experience VARCHAR(100),
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    employer_id BIGINT NOT NULL,
    CONSTRAINT fk_jobs_employer FOREIGN KEY (employer_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS applications (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    student_id BIGINT NOT NULL,
    job_id BIGINT NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'APPLIED',
    applied_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_applications_student FOREIGN KEY (student_id) REFERENCES users(id) ON DELETE CASCADE,
    CONSTRAINT fk_applications_job FOREIGN KEY (job_id) REFERENCES jobs(id) ON DELETE CASCADE,
    CONSTRAINT uk_student_job UNIQUE (student_id, job_id)
);

INSERT INTO users (name, email, password, role, skills, experience, location)
SELECT 'Default Employer', 'employer@example.com', '$2a$10$7EqJtq98hPqEX7fNZaFWoOHiD7JlD8ZxP4pR9f1zFh2RFxYDs2fzW', 'ROLE_EMPLOYER', 'Hiring, Recruitment', '5 years', 'Bangalore'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE email = 'employer@example.com');
