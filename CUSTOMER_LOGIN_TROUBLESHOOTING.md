# Customer Login Troubleshooting

## Issue: Cannot login with `john.customer@example.com` / `password123`

### Possible Causes:

1. **Customer was created by Admin** - Admin-created customers have default password `defaultPassword123`
2. **Customer doesn't exist** - The email might not be in the database
3. **Wrong password** - Password doesn't match what's stored

## Solutions:

### Solution 1: Try Default Admin Password

If the customer was created by an admin, try:
- **Email:** `john.customer@example.com`
- **Password:** `defaultPassword123`

### Solution 2: Check if Customer Exists

Run this SQL query to check:
```sql
SELECT u.email, u.role, c.name 
FROM users u 
LEFT JOIN customers c ON u.id = c.user_id 
WHERE u.email = 'john.customer@example.com';
```

### Solution 3: Create New Customer via Signup

1. Go to login page
2. Click **"Sign up"**
3. Create a new account with:
   - **Name:** `John Customer`
   - **Email:** `john.customer@example.com` (or use a different email)
   - **Password:** `password123`
   - **Phone:** `+1234567890`
4. Click **"Sign up"**

This will create the customer with the password you specify.

### Solution 4: Reset Password (SQL)

If you want to set the password for existing customer:

```sql
-- First, get the user ID
SELECT id FROM users WHERE email = 'john.customer@example.com';

-- Then update the password hash (BCrypt hash for "password123")
-- Note: You'll need to generate a BCrypt hash, or use this Java code:
-- String hash = new BCryptPasswordEncoder().encode("password123");
```

**Easier way:** Just create a new customer via signup with a different email.

## Quick Test:

### Option A: Sign Up as New Customer
1. Go to `http://localhost:3000`
2. Click **"Sign up"**
3. Use:
   - Email: `test.customer@example.com`
   - Password: `password123`
   - Name: `Test Customer`
   - Phone: `+1234567890`
4. After signup, you'll be automatically logged in

### Option B: Use Admin-Created Customer
If customer was created by admin, login with:
- Email: `john.customer@example.com`
- Password: `defaultPassword123`

## Check Browser Console

Open browser DevTools (F12) → Console tab to see the exact error message when login fails.
