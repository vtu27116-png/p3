INSERT INTO users (name, email, password, role, skills, experience, location, resume_path)
VALUES ('John Student', 'student@example.com', '$2a$10$7EqJtq98hPqEX7fNZaFWoOHiD7JlD8ZxP4pR9f1zFh2RFxYDs2fzW', 'ROLE_STUDENT',
        'Java, Spring Boot, MySQL, HTML, CSS', 'Fresher', 'Bangalore', NULL)
ON DUPLICATE KEY UPDATE
    name = VALUES(name),
    password = VALUES(password),
    role = VALUES(role),
    skills = VALUES(skills),
    experience = VALUES(experience),
    location = VALUES(location),
    resume_path = VALUES(resume_path);

INSERT INTO users (name, email, password, role, skills, experience, location, resume_path)
VALUES ('Priya Student', 'priya.student@example.com', '$2a$10$7EqJtq98hPqEX7fNZaFWoOHiD7JlD8ZxP4pR9f1zFh2RFxYDs2fzW', 'ROLE_STUDENT',
        'Python, Django, REST API, SQL', '1 year', 'Hyderabad', NULL)
ON DUPLICATE KEY UPDATE
    name = VALUES(name),
    password = VALUES(password),
    role = VALUES(role),
    skills = VALUES(skills),
    experience = VALUES(experience),
    location = VALUES(location),
    resume_path = VALUES(resume_path);

INSERT INTO users (name, email, password, role, skills, experience, location, resume_path)
VALUES ('Acme Hiring', 'employer@example.com', '$2a$10$7EqJtq98hPqEX7fNZaFWoOHiD7JlD8ZxP4pR9f1zFh2RFxYDs2fzW', 'ROLE_EMPLOYER',
        'Hiring, Recruitment, Talent Acquisition', '5 years', 'Bangalore', NULL)
ON DUPLICATE KEY UPDATE
    name = VALUES(name),
    password = VALUES(password),
    role = VALUES(role),
    skills = VALUES(skills),
    experience = VALUES(experience),
    location = VALUES(location),
    resume_path = VALUES(resume_path);

INSERT INTO users (name, email, password, role, skills, experience, location, resume_path)
VALUES ('TechNova HR', 'hr@technova.com', '$2a$10$7EqJtq98hPqEX7fNZaFWoOHiD7JlD8ZxP4pR9f1zFh2RFxYDs2fzW', 'ROLE_EMPLOYER',
        'Recruitment, HR Operations', '7 years', 'Pune', NULL)
ON DUPLICATE KEY UPDATE
    name = VALUES(name),
    password = VALUES(password),
    role = VALUES(role),
    skills = VALUES(skills),
    experience = VALUES(experience),
    location = VALUES(location),
    resume_path = VALUES(resume_path);

INSERT INTO users (name, email, password, role, skills, experience, location, resume_path)
VALUES ('Portal Admin', 'admin@example.com', '$2a$10$7EqJtq98hPqEX7fNZaFWoOHiD7JlD8ZxP4pR9f1zFh2RFxYDs2fzW', 'ROLE_ADMIN',
        'Administration, Monitoring', '8 years', 'Remote', NULL)
ON DUPLICATE KEY UPDATE
    name = VALUES(name),
    password = VALUES(password),
    role = VALUES(role),
    skills = VALUES(skills),
    experience = VALUES(experience),
    location = VALUES(location),
    resume_path = VALUES(resume_path);

INSERT INTO jobs (title, description, skills, category, salary, location, experience, created_at, employer_id)
SELECT 'Java Spring Boot Developer',
       'Build and maintain backend services for enterprise applications using Spring Boot and MySQL.',
       'Java, Spring Boot, REST API, MySQL', 'Software Development', 650000.00, 'Bangalore', '0-2 years', NOW(),
       (SELECT id FROM users WHERE email = 'employer@example.com')
WHERE NOT EXISTS (SELECT 1 FROM jobs WHERE title = 'Java Spring Boot Developer' AND location = 'Bangalore');

INSERT INTO jobs (title, description, skills, category, salary, location, experience, created_at, employer_id)
SELECT 'Frontend Developer',
       'Work on responsive user interfaces with HTML, CSS, JavaScript, and modern frontend best practices.',
       'HTML, CSS, JavaScript, Responsive Design', 'Frontend', 550000.00, 'Hyderabad', '1-3 years', NOW(),
       (SELECT id FROM users WHERE email = 'employer@example.com')
WHERE NOT EXISTS (SELECT 1 FROM jobs WHERE title = 'Frontend Developer' AND location = 'Hyderabad');

INSERT INTO jobs (title, description, skills, category, salary, location, experience, created_at, employer_id)
SELECT 'Full Stack Engineer',
       'Develop full stack web applications with Java backend services and SQL databases.',
       'Java, Spring Boot, Thymeleaf, SQL', 'Full Stack', 800000.00, 'Pune', '2-4 years', NOW(),
       (SELECT id FROM users WHERE email = 'hr@technova.com')
WHERE NOT EXISTS (SELECT 1 FROM jobs WHERE title = 'Full Stack Engineer' AND location = 'Pune');

INSERT INTO jobs (title, description, skills, category, salary, location, experience, created_at, employer_id)
SELECT 'Backend Java Engineer',
       'Design scalable microservices, optimize APIs, and support backend platform reliability.',
       'Java, Spring Boot, Microservices, MySQL, Kafka', 'Backend', 900000.00, 'Chennai', '2-5 years', NOW(),
       (SELECT id FROM users WHERE email = 'employer@example.com')
WHERE NOT EXISTS (SELECT 1 FROM jobs WHERE title = 'Backend Java Engineer' AND location = 'Chennai');

INSERT INTO jobs (title, description, skills, category, salary, location, experience, created_at, employer_id)
SELECT 'React UI Developer',
       'Build polished, responsive web interfaces and collaborate closely with product and design teams.',
       'React, JavaScript, CSS, REST API, Figma', 'Frontend', 720000.00, 'Bangalore', '1-3 years', NOW(),
       (SELECT id FROM users WHERE email = 'hr@technova.com')
WHERE NOT EXISTS (SELECT 1 FROM jobs WHERE title = 'React UI Developer' AND location = 'Bangalore');

INSERT INTO jobs (title, description, skills, category, salary, location, experience, created_at, employer_id)
SELECT 'Data Analyst',
       'Analyze business data, create dashboards, and generate actionable insights for stakeholders.',
       'SQL, Excel, Power BI, Python, Data Visualization', 'Data', 680000.00, 'Mumbai', '1-3 years', NOW(),
       (SELECT id FROM users WHERE email = 'employer@example.com')
WHERE NOT EXISTS (SELECT 1 FROM jobs WHERE title = 'Data Analyst' AND location = 'Mumbai');

INSERT INTO jobs (title, description, skills, category, salary, location, experience, created_at, employer_id)
SELECT 'DevOps Engineer',
       'Automate CI/CD pipelines, manage cloud infrastructure, and improve deployment reliability.',
       'AWS, Docker, Kubernetes, Jenkins, Linux', 'DevOps', 1100000.00, 'Hyderabad', '3-5 years', NOW(),
       (SELECT id FROM users WHERE email = 'hr@technova.com')
WHERE NOT EXISTS (SELECT 1 FROM jobs WHERE title = 'DevOps Engineer' AND location = 'Hyderabad');

INSERT INTO jobs (title, description, skills, category, salary, location, experience, created_at, employer_id)
SELECT 'QA Automation Engineer',
       'Create automated regression suites and improve product quality across web applications.',
       'Selenium, Java, TestNG, API Testing, JMeter', 'Quality Assurance', 750000.00, 'Noida', '2-4 years', NOW(),
       (SELECT id FROM users WHERE email = 'employer@example.com')
WHERE NOT EXISTS (SELECT 1 FROM jobs WHERE title = 'QA Automation Engineer' AND location = 'Noida');

INSERT INTO jobs (title, description, skills, category, salary, location, experience, created_at, employer_id)
SELECT 'Business Analyst',
       'Translate stakeholder requirements into functional specifications and delivery-ready documentation.',
       'Business Analysis, SQL, Documentation, Agile, Communication', 'Business', 700000.00, 'Pune', '2-4 years', NOW(),
       (SELECT id FROM users WHERE email = 'hr@technova.com')
WHERE NOT EXISTS (SELECT 1 FROM jobs WHERE title = 'Business Analyst' AND location = 'Pune');

INSERT INTO jobs (title, description, skills, category, salary, location, experience, created_at, employer_id)
SELECT 'Python Developer',
       'Develop backend services and automation workflows for internal and customer-facing systems.',
       'Python, Django, REST API, PostgreSQL, Git', 'Software Development', 780000.00, 'Hyderabad', '1-3 years', NOW(),
       (SELECT id FROM users WHERE email = 'employer@example.com')
WHERE NOT EXISTS (SELECT 1 FROM jobs WHERE title = 'Python Developer' AND location = 'Hyderabad');

INSERT INTO jobs (title, description, skills, category, salary, location, experience, created_at, employer_id)
SELECT 'Cloud Support Engineer',
       'Support cloud-based applications, troubleshoot incidents, and maintain service SLAs.',
       'AWS, Linux, Monitoring, Networking, Support', 'Cloud', 620000.00, 'Remote', '0-2 years', NOW(),
       (SELECT id FROM users WHERE email = 'hr@technova.com')
WHERE NOT EXISTS (SELECT 1 FROM jobs WHERE title = 'Cloud Support Engineer' AND location = 'Remote');

INSERT INTO jobs (title, description, skills, category, salary, location, experience, created_at, employer_id)
SELECT 'UI UX Designer',
       'Create wireframes, prototypes, and user-centered experiences for web and mobile products.',
       'Figma, Wireframing, Prototyping, UX Research, Design Systems', 'Design', 730000.00, 'Bangalore', '1-3 years', NOW(),
       (SELECT id FROM users WHERE email = 'employer@example.com')
WHERE NOT EXISTS (SELECT 1 FROM jobs WHERE title = 'UI UX Designer' AND location = 'Bangalore');

INSERT INTO jobs (title, description, skills, category, salary, location, experience, created_at, employer_id)
SELECT 'Product Manager',
       'Drive product strategy, prioritize roadmaps, and coordinate execution across engineering and business teams.',
       'Product Strategy, Agile, Roadmapping, Analytics, Stakeholder Management', 'Product', 1400000.00, 'Gurugram', '4-7 years', NOW(),
       (SELECT id FROM users WHERE email = 'hr@technova.com')
WHERE NOT EXISTS (SELECT 1 FROM jobs WHERE title = 'Product Manager' AND location = 'Gurugram');

INSERT INTO applications (student_id, job_id, status, applied_at)
VALUES (
    (SELECT id FROM users WHERE email = 'student@example.com'),
    (SELECT id FROM jobs WHERE title = 'Java Spring Boot Developer' AND location = 'Bangalore'),
    'APPLIED',
    NOW()
)
ON DUPLICATE KEY UPDATE
    status = VALUES(status),
    applied_at = VALUES(applied_at);

INSERT INTO applications (student_id, job_id, status, applied_at)
VALUES (
    (SELECT id FROM users WHERE email = 'priya.student@example.com'),
    (SELECT id FROM jobs WHERE title = 'Full Stack Engineer' AND location = 'Pune'),
    'SHORTLISTED',
    NOW()
)
ON DUPLICATE KEY UPDATE
    status = VALUES(status),
    applied_at = VALUES(applied_at);
