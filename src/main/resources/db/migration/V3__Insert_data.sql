-- Migration V3: Insert initial seed data (FIXED VERSION)
-- Using explicit IDs and proper H2 syntax

-- Clear any existing data (for clean migration)
DELETE FROM fines;
DELETE FROM loans;
DELETE FROM reservations;
DELETE FROM book_copies;
DELETE FROM book_categories;
DELETE FROM book_authors;
DELETE FROM books;
DELETE FROM categories;
DELETE FROM authors;
DELETE FROM publishers;
DELETE FROM members;
DELETE FROM users;

-- Reset sequences for H2
ALTER TABLE users ALTER COLUMN id RESTART WITH 1;
ALTER TABLE authors ALTER COLUMN id RESTART WITH 1;
ALTER TABLE categories ALTER COLUMN id RESTART WITH 1;
ALTER TABLE publishers ALTER COLUMN id RESTART WITH 1;
ALTER TABLE books ALTER COLUMN id RESTART WITH 1;
ALTER TABLE book_copies ALTER COLUMN id RESTART WITH 1;
ALTER TABLE members ALTER COLUMN id RESTART WITH 1;
ALTER TABLE loans ALTER COLUMN id RESTART WITH 1;
ALTER TABLE reservations ALTER COLUMN id RESTART WITH 1;
ALTER TABLE fines ALTER COLUMN id RESTART WITH 1;
ALTER TABLE audit_logs ALTER COLUMN id RESTART WITH 1;

-- Insert sample publishers with explicit IDs
INSERT INTO publishers (id, name) VALUES 
    (1, 'Penguin Random House'),
    (2, 'HarperCollins'),
    (3, 'Simon & Schuster'),
    (4, 'Macmillan'),
    (5, 'Hachette Book Group');

-- Insert sample categories
INSERT INTO categories (id, name, slug) VALUES 
    (1, 'Fiction', 'fiction'),
    (2, 'Science Fiction', 'science-fiction'),
    (3, 'Fantasy', 'fantasy'),
    (4, 'Mystery', 'mystery'),
    (5, 'Romance', 'romance'),
    (6, 'Thriller', 'thriller'),
    (7, 'Biography', 'biography'),
    (8, 'History', 'history'),
    (9, 'Science', 'science'),
    (10, 'Technology', 'technology');

-- Insert sample authors
INSERT INTO authors (id, name) VALUES 
    (1, 'George Orwell'),
    (2, 'J.K. Rowling'),
    (3, 'J.R.R. Tolkien'),
    (4, 'Agatha Christie'),
    (5, 'Stephen King'),
    (6, 'Isaac Asimov'),
    (7, 'Frank Herbert'),
    (8, 'Margaret Atwood'),
    (9, 'Neil Gaiman'),
    (10, 'Terry Pratchett');

-- Insert sample books
INSERT INTO books (id, isbn, title, subtitle, description, language, publication_year, publisher_id) VALUES 
    (1, '9780451524935', '1984', NULL, 'A dystopian social science fiction novel', 'EN', 1949, 1),
    (2, '9780439554930', 'Harry Potter and the Philosopher''s Stone', NULL, 'The first novel in the Harry Potter series', 'EN', 1997, 2),
    (3, '9780547928227', 'The Hobbit', 'There and Back Again', 'Fantasy novel about Bilbo Baggins', 'EN', 1937, 3),
    (4, '9780061120084', 'To Kill a Mockingbird', NULL, 'Novel about racial inequality', 'EN', 1960, 4),
    (5, '9780553296983', 'Foundation', NULL, 'First book in the Foundation series', 'EN', 1951, 5);

-- Link books to authors
INSERT INTO book_authors (book_id, author_id) VALUES 
    (1, 1),  -- 1984 -> George Orwell
    (2, 2),  -- Harry Potter -> J.K. Rowling
    (3, 3),  -- The Hobbit -> J.R.R. Tolkien
    (4, 1),  -- To Kill a Mockingbird -> George Orwell (just for example)
    (5, 6);  -- Foundation -> Isaac Asimov

-- Link books to categories
INSERT INTO book_categories (book_id, category_id) VALUES 
    (1, 2),  -- 1984 -> Science Fiction
    (2, 3),  -- Harry Potter -> Fantasy
    (3, 3),  -- The Hobbit -> Fantasy
    (4, 1),  -- To Kill a Mockingbird -> Fiction
    (5, 2);  -- Foundation -> Science Fiction

-- Insert sample book copies
INSERT INTO book_copies (id, book_id, barcode, status, location_code) VALUES 
    (1, 1, 'BC-1984-001', 'AVAILABLE', 'FIC-001-A'),
    (2, 1, 'BC-1984-002', 'AVAILABLE', 'FIC-001-B'),
    (3, 2, 'BC-HP-001', 'AVAILABLE', 'FAN-001-A'),
    (4, 2, 'BC-HP-002', 'AVAILABLE', 'FAN-001-B'),
    (5, 2, 'BC-HP-003', 'MAINTENANCE', 'FAN-001-C'),
    (6, 3, 'BC-HOB-001', 'AVAILABLE', 'FAN-002-A'),
    (7, 4, 'BC-TKM-001', 'AVAILABLE', 'FIC-002-A'),
    (8, 5, 'BC-FOUND-001', 'AVAILABLE', 'SF-001-A');

-- Insert default users with BCrypt hashed passwords
-- Password for all: "password123"
INSERT INTO users (id, email, password_hash, role, enabled) VALUES 
    (1, 'admin@library.com', '$2a$10$Wp.L2O0jX8n1.6o9Y41jP.eP4Qz79iN6/Y2k1dF4N.2z1S2s9R0c.', 'ADMIN', true),
    (2, 'librarian@library.com', '$2a$10$Wp.L2O0jX8n1.6o9Y41jP.eP4Qz79iN6/Y2k1dF4N.2z1S2s9R0c.', 'LIBRARIAN', true),
    (3, 'member@library.com', '$2a$10$Wp.L2O0jX8n1.6o9Y41jP.eP4Qz79iN6/Y2k1dF4N.2z1S2s9R0c.', 'MEMBER', true);

-- Insert members linked to users
INSERT INTO members (id, user_id, membership_type, max_loans, loan_period_days) VALUES 
    (1, 1, 'STAFF', 10, 30),
    (2, 2, 'STAFF', 10, 30),
    (3, 3, 'STUDENT', 5, 21);