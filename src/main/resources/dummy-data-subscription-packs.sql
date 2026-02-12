-- Dummy Data for Subscription Packs Table
-- Run this script manually in your MySQL database if you prefer SQL over Java initialization

-- Clear existing data (optional - be careful in production!)
-- DELETE FROM subscription_packs;

-- Insert dummy subscription packs
INSERT INTO subscription_packs (name, description, sku, price, validity_months, created_at, updated_at, deleted_at) VALUES
('Basic Plan', 'Perfect for individuals getting started. Includes essential features and basic support.', 'basic-plan', 9.99, 1, NOW(), NULL, NULL),
('Standard Plan', 'Ideal for small teams. Includes all basic features plus advanced tools and priority support.', 'standard-plan', 19.99, 1, NOW(), NULL, NULL),
('Premium Plan', 'Best for growing businesses. Full access to all features, advanced analytics, and 24/7 support.', 'premium-plan', 29.99, 1, NOW(), NULL, NULL),
('Enterprise Plan', 'For large organizations. Custom solutions, dedicated support, and enterprise-grade security.', 'enterprise-plan', 99.99, 1, NOW(), NULL, NULL),
('Basic Plan - Annual', 'Basic plan with 12 months validity. Save 20% compared to monthly billing.', 'basic-plan-annual', 95.90, 12, NOW(), NULL, NULL),
('Standard Plan - Annual', 'Standard plan with 12 months validity. Save 20% compared to monthly billing.', 'standard-plan-annual', 191.90, 12, NOW(), NULL, NULL),
('Premium Plan - Annual', 'Premium plan with 12 months validity. Save 20% compared to monthly billing.', 'premium-plan-annual', 287.90, 12, NOW(), NULL, NULL),
('Enterprise Plan - Annual', 'Enterprise plan with 12 months validity. Save 20% compared to monthly billing.', 'enterprise-plan-annual', 959.90, 12, NOW(), NULL, NULL),
('Starter Pack', 'Entry-level subscription for new users. 3 months validity with basic features.', 'starter-pack', 24.99, 3, NOW(), NULL, NULL),
('Professional Pack', 'For professionals who need advanced features. 6 months validity.', 'professional-pack', 119.94, 6, NOW(), NULL, NULL);

-- Verify the data
SELECT id, name, sku, price, validity_months, created_at FROM subscription_packs ORDER BY price;
