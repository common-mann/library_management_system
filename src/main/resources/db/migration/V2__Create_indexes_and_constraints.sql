-- Migration V2: Create indexes and additional constraints
-- Indexes improve query performance for frequently searched columns

-- Indexes for Books table
CREATE INDEX idx_books_isbn ON books(isbn);
CREATE INDEX idx_books_title ON books(title);
CREATE INDEX idx_books_publication_year ON books(publication_year);
CREATE INDEX idx_books_publisher_id ON books(publisher_id);

-- Indexes for Authors table
CREATE INDEX idx_authors_name ON authors(name);

-- Indexes for Book Copies table
CREATE INDEX idx_book_copies_barcode ON book_copies(barcode);
CREATE INDEX idx_book_copies_book_id ON book_copies(book_id);
CREATE INDEX idx_book_copies_status ON book_copies(status);

-- Indexes for Loans table
CREATE INDEX idx_loans_member_id ON loans(member_id);
CREATE INDEX idx_loans_copy_id ON loans(copy_id);
CREATE INDEX idx_loans_due_at_status ON loans(due_at, status);
CREATE INDEX idx_loans_status ON loans(status);
CREATE INDEX idx_loans_returned_at ON loans(returned_at);

-- Indexes for Reservations table
CREATE INDEX idx_reservations_book_id_status ON reservations(book_id, status);
CREATE INDEX idx_reservations_member_id ON reservations(member_id);
CREATE INDEX idx_reservations_created_at ON reservations(created_at);
CREATE INDEX idx_reservations_expires_at ON reservations(expires_at);

-- Indexes for Fines table
CREATE INDEX idx_fines_loan_id ON fines(loan_id);
CREATE INDEX idx_fines_status ON fines(status);
CREATE INDEX idx_fines_settled_at ON fines(settled_at);

-- Indexes for Audit Logs table
CREATE INDEX idx_audit_logs_user_id ON audit_logs(user_id);
CREATE INDEX idx_audit_logs_entity_type_id ON audit_logs(entity_type, entity_id);
CREATE INDEX idx_audit_logs_timestamp ON audit_logs(timestamp);
CREATE INDEX idx_audit_logs_action ON audit_logs(action);

-- Indexes for Users table
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_users_role ON users(role);

-- Indexes for Members table
CREATE INDEX idx_members_user_id ON members(user_id);
CREATE INDEX idx_members_membership_type ON members(membership_type);

-- Additional constraints for data integrity
ALTER TABLE books ADD CONSTRAINT chk_publication_year 
    CHECK (publication_year IS NULL OR publication_year BETWEEN 1000 AND EXTRACT(YEAR FROM CURRENT_DATE) + 10);

ALTER TABLE loans ADD CONSTRAINT chk_loan_dates 
    CHECK (issued_at <= due_at AND (returned_at IS NULL OR returned_at >= issued_at));

ALTER TABLE reservations ADD CONSTRAINT chk_reservation_dates 
    CHECK (expires_at IS NULL OR expires_at > created_at);