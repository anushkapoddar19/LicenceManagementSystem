-- Fix enum case issues in database
-- Run this script to update any lowercase enum values to uppercase

-- Fix User roles
UPDATE users SET role = UPPER(role) WHERE role IN ('admin', 'customer');

-- Fix Subscription statuses
UPDATE subscriptions SET status = UPPER(status) 
WHERE status IN ('requested', 'approved', 'active', 'inactive', 'expired');

-- Verify the updates
SELECT 'Users with lowercase roles:' as check_type, COUNT(*) as count 
FROM users 
WHERE role IN ('admin', 'customer')
UNION ALL
SELECT 'Subscriptions with lowercase status:' as check_type, COUNT(*) as count 
FROM subscriptions 
WHERE status IN ('requested', 'approved', 'active', 'inactive', 'expired');
