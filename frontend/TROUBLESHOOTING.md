# Troubleshooting Authentication Issues

## Common Issues and Solutions

### 1. "Authentication failed" Error

#### Check Backend is Running
```powershell
# In a separate terminal, verify backend is running
curl http://localhost:8080/api/admin/login
# Or open in browser: http://localhost:8080/api/admin/login
```

If you get a connection error, start the backend:
```powershell
cd C:\Users\Perennial\generated\LicenceManagementSystem
mvn spring-boot:run
```

#### Check Browser Console
1. Open browser Developer Tools (F12)
2. Go to "Console" tab
3. Look for red error messages
4. Go to "Network" tab
5. Try logging in again
6. Check the failed request - look at:
   - Request URL
   - Status code
   - Response body

#### Verify Credentials
Make sure you're using the correct credentials:
- **Admin**: `admin@gmail.com` / `defaultPassword123`
- Or create a new admin user in the database

#### Check CORS Configuration
The backend should allow requests from `http://localhost:3000`. Check `SecurityConfig.java`:
```java
configuration.setAllowedOrigins(List.of("*")); // Should allow localhost:3000
```

### 2. Network Error / Cannot Connect

**Symptoms:**
- "Network Error" in console
- "ERR_NETWORK" error
- Request fails immediately

**Solutions:**
1. Verify backend is running on port 8080
2. Check Vite proxy configuration in `vite.config.ts`
3. Try accessing API directly: `http://localhost:8080/api/admin/login`
4. Check firewall settings

### 3. CORS Error

**Symptoms:**
- "CORS policy" error in console
- Request shows "CORS" in error message

**Solutions:**
1. Check backend `SecurityConfig.java` allows `localhost:3000`
2. Verify CORS is enabled in Spring Security
3. Check backend logs for CORS errors

### 4. 401 Unauthorized

**Symptoms:**
- Login succeeds but immediately redirected to login
- "Unauthorized" error

**Solutions:**
1. Check JWT token is being saved in localStorage
2. Verify token format in browser DevTools > Application > Local Storage
3. Check backend JWT secret matches
4. Token might be expired - try logging in again

### 5. 404 Not Found

**Symptoms:**
- "404" error when trying to login
- API endpoint not found

**Solutions:**
1. Verify API endpoint: `/api/admin/login` or `/api/customer/login`
2. Check backend controller mapping
3. Ensure backend is running and endpoints are registered

## Debugging Steps

### Step 1: Check Backend Status
```powershell
# Test if backend is responding
Invoke-WebRequest -Uri "http://localhost:8080/api/admin/login" -Method POST -ContentType "application/json" -Body '{"email":"test","password":"test"}'
```

### Step 2: Check Frontend Network Requests
1. Open browser DevTools (F12)
2. Go to "Network" tab
3. Try logging in
4. Find the login request
5. Check:
   - Request URL (should be `http://localhost:3000/api/admin/login`)
   - Request payload (should have email and password)
   - Response status
   - Response body

### Step 3: Check Browser Console
Look for JavaScript errors that might prevent the request

### Step 4: Verify Credentials in Database
```sql
-- Check if admin user exists
SELECT * FROM users WHERE email = 'admin@gmail.com';

-- If password doesn't match, you may need to update it
-- Or create a new admin user
```

## Quick Test

Test the API directly with curl or Postman:

```powershell
# Admin login test
$body = @{
    email = "admin@gmail.com"
    password = "defaultPassword123"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/admin/login" -Method POST -ContentType "application/json" -Body $body
```

If this works, the issue is in the frontend. If it doesn't, the issue is in the backend.

## Common Fixes

1. **Restart Backend**: Sometimes a restart fixes connection issues
2. **Clear Browser Cache**: Clear localStorage and cookies
3. **Check Ports**: Ensure 8080 (backend) and 3000 (frontend) are not in use
4. **Verify Environment**: Make sure you're using the correct URLs

## Still Having Issues?

1. Check backend logs for errors
2. Check frontend console for errors
3. Verify all dependencies are installed
4. Try a different browser
5. Check if antivirus/firewall is blocking connections
