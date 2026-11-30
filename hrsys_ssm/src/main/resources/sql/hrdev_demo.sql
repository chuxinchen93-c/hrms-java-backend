-- 薪酬演示数据（在职 + 试用期）
INSERT INTO salary(emp_id, salary_month, base, perf_bonus, allowance, social, tax, create_time, modify_time)
SELECT id, '2026-11', 6500 + (id % 6) * 500, 600 + (id % 5) * 300, 300 + (id % 3) * 200,
       ROUND((6500 + (id % 6) * 500) * 0.105, 2), 120 + (id % 5) * 60, NOW(), NOW()
FROM employee WHERE status IN ('在职', '试用期');

UPDATE salary SET gross = ROUND(base + perf_bonus + allowance, 2), net = ROUND(base + perf_bonus + allowance - social - tax, 2);

-- 绩效演示数据（月度周期）
INSERT INTO performance(emp_id, cycle_type, cycle, score, grade, comment, assessor, create_time, modify_time)
SELECT id, '月度', '2026-11', s.score,
       CASE WHEN s.score >= 90 THEN 'S' WHEN s.score >= 80 THEN 'A' WHEN s.score >= 70 THEN 'B' ELSE 'C' END,
       '本周期目标达成良好，绩效表现稳定，持续跟进关键指标。', '周以宁', NOW(), NOW()
FROM (SELECT id, 72 + (id % 25) AS score FROM employee WHERE status IN ('在职', '试用期')) s;

-- 培训演示数据
INSERT INTO training(course, trainer, category, emp_id, status, start_date, finish_date, score, certificate, remark, create_time, modify_time) VALUES
('新员工入职培训', '周以宁', '合规', 84, '已完成', '2026-11-02', '2026-11-03', 92, '入职培训合格证', '完成公司制度与流程学习', NOW(), NOW()),
('前端 Vue3 进阶实战', '陈默', '技能', 102, '已完成', '2026-11-05', '2026-11-09', 88, 'Vue3 进阶证书', '组件化与组合式 API 专题', NOW(), NOW()),
('团队管理与沟通', '梁知', '管理', 185, '已完成', '2026-11-06', '2026-11-07', 90, '管理能力证书', '团队协作与反馈沟通', NOW(), NOW()),
('数据安全与合规', '周以宁', '合规', 183, '进行中', '2026-11-20', NULL, NULL, NULL, '信息安全规范学习中', NOW(), NOW()),
('SQL 与数据库实战', '陈默', '技能', 187, '已完成', '2026-11-10', '2026-11-12', 85, '数据库应用证书', '查询优化与表设计', NOW(), NOW()),
('职场高效沟通', '梁知', '管理', 190, '未开始', NULL, NULL, NULL, NULL, '待排期', NOW(), NOW()),
('前端 Vue3 进阶实战', '陈默', '技能', 189, '进行中', '2026-11-18', NULL, NULL, NULL, '组件封装练习中', NOW(), NOW()),
('新员工入职培训', '周以宁', '合规', 192, '已完成', '2026-11-04', '2026-11-04', 95, '入职培训合格证', '制度学习考核通过', NOW(), NOW()),
('团队管理与沟通', '梁知', '管理', 191, '未开始', NULL, NULL, NULL, NULL, '待排期', NOW(), NOW()),
('数据安全与合规', '周以宁', '合规', 196, '已完成', '2026-11-08', '2026-11-08', 87, '合规培训证书', '保密协议与安全规范', NOW(), NOW());
