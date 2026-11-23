CREATE DATABASE IF NOT EXISTS algo_arena;
USE algo_arena;

CREATE TABLE IF NOT EXISTS users (
  user_id INT PRIMARY KEY AUTO_INCREMENT,
  username VARCHAR(30) NOT NULL UNIQUE,
  email VARCHAR(120) NOT NULL UNIQUE,
  password_hash CHAR(64) NOT NULL,
  role VARCHAR(10) NOT NULL DEFAULT 'USER',
  xp INT NOT NULL DEFAULT 0,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS problems (
  problem_id INT PRIMARY KEY AUTO_INCREMENT,
  title VARCHAR(150) NOT NULL,
  description TEXT NOT NULL,
  difficulty ENUM('EASY','MEDIUM','HARD') NOT NULL,
  sample_input TEXT,
  sample_output TEXT,
  xp INT NOT NULL DEFAULT 10
);

CREATE TABLE IF NOT EXISTS test_cases (
  test_case_id INT PRIMARY KEY AUTO_INCREMENT,
  problem_id INT NOT NULL,
  input_data TEXT NOT NULL,
  expected_output TEXT NOT NULL,
  is_sample BOOLEAN NOT NULL DEFAULT FALSE,
  CONSTRAINT fk_test_problem FOREIGN KEY(problem_id) REFERENCES problems(problem_id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS submissions (
  submission_id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id INT NOT NULL,
  problem_id INT NOT NULL,
  language VARCHAR(20) NOT NULL DEFAULT 'JAVA',
  source_code MEDIUMTEXT NOT NULL,
  status VARCHAR(30) NOT NULL,
  details TEXT,
  submitted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  CONSTRAINT fk_submission_user FOREIGN KEY(user_id) REFERENCES users(user_id),
  CONSTRAINT fk_submission_problem FOREIGN KEY(problem_id) REFERENCES problems(problem_id)
);

CREATE TABLE IF NOT EXISTS user_progress (
  user_id INT NOT NULL,
  problem_id INT NOT NULL,
  xp_awarded INT NOT NULL,
  solved_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY(user_id, problem_id),
  CONSTRAINT fk_progress_user FOREIGN KEY(user_id) REFERENCES users(user_id),
  CONSTRAINT fk_progress_problem FOREIGN KEY(problem_id) REFERENCES problems(problem_id)
);

INSERT INTO problems(title,description,difficulty,sample_input,sample_output,xp) VALUES
('Sum of Two Numbers','Read two integers and print their sum.','EASY','4 5','9',10),
('Even or Odd','Read one integer and print EVEN or ODD.','EASY','7','ODD',10),
('Maximum of Three','Read three integers and print the largest.','MEDIUM','3 9 4','9',20);

INSERT INTO test_cases(problem_id,input_data,expected_output,is_sample) VALUES
(1,'4 5','9',TRUE),(1,'-2 8','6',FALSE),(1,'100 200','300',FALSE),
(2,'7','ODD',TRUE),(2,'12','EVEN',FALSE),
(3,'3 9 4','9',TRUE),(3,'-1 -5 -3','-1',FALSE);
