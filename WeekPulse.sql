-- ===================================================
-- WeekPulse SQL Database
-- Weekly Planning & Consistency Enforcing System
-- ======================================================

-- users table
create table users(
user_id int auto_increment primary key,
name varchar(50) not null,
email varchar(100) not null,
password_hash varchar(255) not null,
created_at datetime default current_timestamp
);