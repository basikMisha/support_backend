INSERT INTO users (
    id, username, email, password, first_name, last_name, role
)
VALUES
    (
        1, 'admin', 'admin@test.com',
        '$2a$10$DAFz02ikxSSnSbMN5L1PKOQexz0vDdJi.gUZciZGBUn3HTk2NUcjK',
        'System', 'Administrator', 'ADMIN'
    ),
    (
        2, 'ivan.petrov', 'ivan@test.com',
        '$2a$10$jAaFzljVjVbxuAeZEJNwg.ZEcKz9H/t4t1dV3aKP6OsPHG5rCKGWC',
        'Ivan', 'Petrov', 'SPECIALIST'
    ),
    (
        3, 'anna.smirnova', 'anna@test.com',
        '$2a$10$jAaFzljVjVbxuAeZEJNwg.ZEcKz9H/t4t1dV3aKP6OsPHG5rCKGWC',
        'Anna', 'Smirnova', 'SPECIALIST'
    ),
    (
        4, 'alex.sidorov', 'alex@test.com',
        '$2a$10$jAaFzljVjVbxuAeZEJNwg.ZEcKz9H/t4t1dV3aKP6OsPHG5rCKGWC',
        'Alex', 'Sidorov', 'SPECIALIST'
    );

INSERT INTO projects (id, name, description)
VALUES
    (
        1, 'CRM System',
        'Development of a customer relationship management system'
    ),
    (
        2, 'Support Portal',
        'Development of a technical support portal'
    ),
    (
        3, 'Internal Tools',
        'Development of internal company tools'
    );

INSERT INTO tasks (
    id, title, description, status, priority,
    created_at, updated_at,
    project_id, user_id, created_by_id
)
VALUES
    (
        1, 'Implement authentication',
        'Implement login and JWT authentication',
        'IN_PROGRESS', 'HIGH',
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP,
        1, 2, 1
    ),
    (
        2, 'Create customer profile',
        'Implement customer profile page',
        'NEW', 'MEDIUM',
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP,
        1, 3, 1
    ),
    (
        3, 'Fix customer search',
        'Fix search functionality for customers',
        'RESOLVED', 'LOW',
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP,
        1, 2, 1
    ),
    (
        4, 'Create support ticket form',
        'Implement a form for creating support tickets',
        'IN_PROGRESS', 'HIGH',
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP,
        2, 3, 1
    ),
    (
        5, 'Add ticket filtering',
        'Add filtering by ticket status and priority',
        'NEW', 'MEDIUM',
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP,
        2, NULL, 1
    ),
    (
        6, 'Implement ticket details',
        'Create a detailed ticket information page',
        'RESOLVED', 'MEDIUM',
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP,
        2, 4, 1
    ),
    (
        7, 'Create user management',
        'Implement internal user management',
        'NEW', 'HIGH',
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP,
        3, 4, 1
    ),
    (
        8, 'Add application logging',
        'Configure application logging',
        'IN_PROGRESS', 'LOW',
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP,
        3, 2, 1
    ),
    (
        9, 'Update documentation',
        'Prepare project documentation',
        'RESOLVED', 'LOW',
        CURRENT_TIMESTAMP, CURRENT_TIMESTAMP,
        3, NULL, 1
    );

SELECT setval(
               pg_get_serial_sequence('users', 'id'),
               (SELECT MAX(id) FROM users)
       );

SELECT setval(
               pg_get_serial_sequence('projects', 'id'),
               (SELECT MAX(id) FROM projects)
       );

SELECT setval(
               pg_get_serial_sequence('tasks', 'id'),
               (SELECT MAX(id) FROM tasks)
       );