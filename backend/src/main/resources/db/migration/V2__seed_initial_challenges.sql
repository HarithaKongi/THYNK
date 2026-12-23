INSERT INTO challenge (title, category, difficulty, prompt, options, correct_answer, explanation, points)
VALUES
('The missing number', 'Logic', 'Beginner', 'What number comes next? 2, 6, 12, 20, 30, ?', '["36","40","42","44"]'::jsonb, '42', 'The gaps are +4, +6, +8, +10, then +12. The answer is 42.', 120),
('Quick recall', 'Memory', 'Beginner', 'Remember 8 · 3 · 9 · 1 · 5. Which digit was in the middle?', '["9","1","3","5"]'::jsonb, '9', 'The third digit, in the middle, is 9.', 160),
('Word connections', 'Reasoning', 'Beginner', 'Book is to reading as fork is to…', '["Drawing","Writing","Eating","Cooking"]'::jsonb, 'Eating', 'A book is used for reading; a fork is used for eating.', 100);
