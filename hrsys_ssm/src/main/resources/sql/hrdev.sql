-- 薪酬工资表
CREATE TABLE IF NOT EXISTS salary (
  id INT PRIMARY KEY AUTO_INCREMENT,
  emp_id INT,
  salary_month VARCHAR(10),
  base DECIMAL(10,2),
  perf_bonus DECIMAL(10,2),
  allowance DECIMAL(10,2),
  social DECIMAL(10,2),
  tax DECIMAL(10,2),
  gross DECIMAL(10,2),
  net DECIMAL(10,2),
  create_time DATETIME,
  modify_time DATETIME
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 绩效考核表
CREATE TABLE IF NOT EXISTS performance (
  id INT PRIMARY KEY AUTO_INCREMENT,
  emp_id INT,
  cycle_type VARCHAR(10),
  cycle VARCHAR(20),
  score INT,
  grade VARCHAR(2),
  comment VARCHAR(255),
  assessor VARCHAR(50),
  create_time DATETIME,
  modify_time DATETIME
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- 培训发展表
CREATE TABLE IF NOT EXISTS training (
  id INT PRIMARY KEY AUTO_INCREMENT,
  course VARCHAR(100),
  trainer VARCHAR(50),
  category VARCHAR(20),
  emp_id INT,
  status VARCHAR(10),
  start_date DATE,
  finish_date DATE,
  score INT,
  certificate VARCHAR(100),
  remark VARCHAR(255),
  create_time DATETIME,
  modify_time DATETIME
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;
