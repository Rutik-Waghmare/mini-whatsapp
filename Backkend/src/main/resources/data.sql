-- Create database if not exists
CREATE DATABASE IF NOT EXISTS whatsapp_db;
USE whatsapp_db;

-- Insert sample users
INSERT INTO users (username, password, profile_picture, status, last_seen, created_at) VALUES
                                                                                           ('john_doe', 'password123', 'https://example.com/avatars/john.jpg', 'Hey there! I am using Mini WhatsApp', NOW() - INTERVAL 30 MINUTE, NOW() - INTERVAL 10 DAY),
                                                                                           ('jane_smith', 'password123', 'https://example.com/avatars/jane.jpg', 'Available for chat', NOW() - INTERVAL 5 MINUTE, NOW() - INTERVAL 9 DAY),
                                                                                           ('mike_wilson', 'password123', 'https://example.com/avatars/mike.jpg', 'At work', NOW() - INTERVAL 2 HOUR, NOW() - INTERVAL 8 DAY),
                                                                                           ('sarah_jones', 'password123', 'https://example.com/avatars/sarah.jpg', 'Busy right now', NOW() - INTERVAL 1 DAY, NOW() - INTERVAL 7 DAY),
                                                                                           ('alex_brown', 'password123', 'https://example.com/avatars/alex.jpg', 'Coding...', NOW(), NOW() - INTERVAL 6 DAY),
                                                                                           ('emma_davis', 'password123', 'https://example.com/avatars/emma.jpg', 'On vacation 🏖️', NOW() - INTERVAL 3 DAY, NOW() - INTERVAL 5 DAY),
                                                                                           ('team_work', 'password123', 'https://example.com/avatars/team.jpg', 'Work group chat', NOW() - INTERVAL 1 HOUR, NOW() - INTERVAL 4 DAY),
                                                                                           ('family_group', 'password123', 'https://example.com/avatars/family.jpg', 'Family matters', NOW() - INTERVAL 30 MINUTE, NOW() - INTERVAL 3 DAY);

-- Insert sample chats (direct and group chats)
INSERT INTO chats (name) VALUES
                             (NULL), -- Direct chat between John and Jane (no name for direct chats)
                             (NULL), -- Direct chat between John and Mike
                             (NULL), -- Direct chat between Jane and Sarah
                             ('Work Team'), -- Group chat
                             ('Family Chat'), -- Group chat
                             (NULL); -- Direct chat between John and Emma

-- Insert chat participants
INSERT INTO chat_participants (chat_id, user_id) VALUES
-- Chat 1: John and Jane (direct)
(1, 1), (1, 2),
-- Chat 2: John and Mike (direct)
(2, 1), (2, 3),
-- Chat 3: Jane and Sarah (direct)
(3, 2), (3, 4),
-- Chat 4: Work Team (group - John, Jane, Mike, Alex)
(4, 1), (4, 2), (4, 3), (4, 5),
-- Chat 5: Family Chat (group - John, Sarah, Emma)
(5, 1), (5, 4), (5, 6),
-- Chat 6: John and Emma (direct)
(6, 1), (6, 6);

-- Insert sample messages
INSERT INTO messages (content, sender_id, chat_id, timestamp, is_read) VALUES
-- Chat 1: John and Jane
('Hey Jane! How are you doing?', 1, 1, NOW() - INTERVAL 45 MINUTE, true),
('Hi John! I''m good, thanks! How about you?', 2, 1, NOW() - INTERVAL 44 MINUTE, true),
('I''m doing great! Just working on some projects.', 1, 1, NOW() - INTERVAL 43 MINUTE, true),
('That sounds interesting! What kind of projects?', 2, 1, NOW() - INTERVAL 42 MINUTE, false),

-- Chat 2: John and Mike
('Mike, are we still meeting tomorrow?', 1, 2, NOW() - INTERVAL 2 HOUR, true),
('Yes, 2 PM at the usual coffee shop.', 3, 2, NOW() - INTERVAL 1 HOUR, true),
('Perfect! I''ll bring the documents.', 1, 2, NOW() - INTERVAL 55 MINUTE, true),
('Great! See you then.', 3, 2, NOW() - INTERVAL 50 MINUTE, false),

-- Chat 3: Jane and Sarah
('Sarah, did you finish the report?', 2, 3, NOW() - INTERVAL 3 HOUR, true),
('Almost done! Just need to add the final charts.', 4, 3, NOW() - INTERVAL 2 HOUR, true),
('Awesome! Let me know when it''s ready for review.', 2, 3, NOW() - INTERVAL 1 HOUR, false),

-- Chat 4: Work Team group chat
('Good morning team!', 1, 4, NOW() - INTERVAL 4 HOUR, true),
('Morning John!', 2, 4, NOW() - INTERVAL 4 HOUR, true),
('Hi everyone! Ready for the day?', 3, 4, NOW() - INTERVAL 3 HOUR, true),
('Just finished the deployment! 🚀', 5, 4, NOW() - INTERVAL 2 HOUR, true),
('That''s great news Alex!', 2, 4, NOW() - INTERVAL 1 HOUR, true),
('Don''t forget we have the team meeting at 3 PM.', 1, 4, NOW() - INTERVAL 30 MINUTE, false),

-- Chat 5: Family Chat group chat
('Family dinner this weekend?', 1, 5, NOW() - INTERVAL 2 DAY, true),
('Yes! I can make it on Saturday.', 4, 5, NOW() - INTERVAL 2 DAY, true),
('Saturday works for me too!', 6, 5, NOW() - INTERVAL 1 DAY, true),
('Should I make my famous lasagna?', 4, 5, NOW() - INTERVAL 1 DAY, true),
('That would be amazing Sarah!', 1, 5, NOW() - INTERVAL 20 HOUR, true),
('Can''t wait! 😋', 6, 5, NOW() - INTERVAL 18 HOUR, false),

-- Chat 6: John and Emma
('Hey Emma, how was your vacation?', 1, 6, NOW() - INTERVAL 1 DAY, true),
('It was wonderful! The beach was amazing. 🌊', 6, 6, NOW() - INTERVAL 20 HOUR, true),
('That sounds fantastic! Any photos?', 1, 6, NOW() - INTERVAL 18 HOUR, true),
('Lots! I''ll share them when I get back.', 6, 6, NOW() - INTERVAL 17 HOUR, false),

-- Additional messages for more realistic data
('Are you working from home today?', 2, 1, NOW() - INTERVAL 40 MINUTE, false),
('Yes, working remotely today.', 1, 1, NOW() - INTERVAL 39 MINUTE, false),

('The project deadline has been moved to next Friday.', 3, 4, NOW() - INTERVAL 25 MINUTE, false),
('Thanks for the update Mike!', 2, 4, NOW() - INTERVAL 24 MINUTE, false),

('Mom wants to know if you''re coming for Thanksgiving.', 4, 5, NOW() - INTERVAL 15 HOUR, false),
('Yes, I''ve already booked my tickets!', 6, 5, NOW() - INTERVAL 14 HOUR, false);

-- Insert some more messages to show unread functionality
INSERT INTO messages (content, sender_id, chat_id, timestamp, is_read) VALUES
                                                                           ('Hey, are you available for a quick call?', 2, 1, NOW() - INTERVAL 10 MINUTE, false),
                                                                           ('I need your help with something important.', 3, 2, NOW() - INTERVAL 5 MINUTE, false),
                                                                           ('Emergency meeting in 15 minutes!', 1, 4, NOW() - INTERVAL 2 MINUTE, false);