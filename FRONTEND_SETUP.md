# Frontend Setup and Testing Guide

## Quick Start

### 1. Install Dependencies

```bash
cd frontend
npm install
```

### 2. Start Development Server

```bash
npm run dev
```

The frontend will be available at `http://localhost:3000`

### 3. Start Backend API

Make sure your Spring Boot backend is running on `http://localhost:8080`

## Testing the Frontend

### Step 1: Access the Application

Open your browser and navigate to: `http://localhost:3000`

### Step 2: Login as Admin

1. Use admin credentials (e.g., `admin@gmail.com` / `defaultPassword123`)
2. You'll be redirected to the Admin Dashboard
3. You can see:
   - Total customers
   - Active subscriptions
   - Pending requests
   - Total revenue
   - Recent activities

### Step 3: Test Admin Features

#### Subscription Packs
- Navigate to "Subscription Packs"
- Click "Add Pack" to create a new subscription pack
- Edit or delete existing packs

#### Customers
- Navigate to "Customers"
- Search for customers
- Create, edit, or delete customers
- View customer details

#### Subscriptions
- Navigate to "Subscriptions"
- Filter by status (requested, approved, active, etc.)
- Approve pending subscription requests
- View all subscriptions

### Step 4: Test Customer Features

#### Logout and Sign Up as Customer

1. Click "Logout" in the top right
2. Click "Sign up" on the login page
3. Fill in:
   - Name
   - Email
   - Password
   - Phone
4. Click "Sign up"

#### Customer Dashboard

After login, you'll see:
- Current subscription (if any)
- Request new subscription button
- Subscription history

#### Request Subscription

1. Click "Request Subscription"
2. Select a subscription pack
3. The request will be submitted
4. Admin needs to approve it

#### View Subscription History

1. Navigate to "Dashboard" in customer menu
2. View all past and current subscriptions

## Features to Test

### ✅ Authentication
- [x] Admin login
- [x] Customer login
- [x] Customer signup
- [x] Logout
- [x] Protected routes

### ✅ Admin Features
- [x] Dashboard statistics
- [x] Create/Edit/Delete subscription packs
- [x] Create/Edit/Delete customers
- [x] View all subscriptions
- [x] Approve subscription requests
- [x] Filter subscriptions by status

### ✅ Customer Features
- [x] View current subscription
- [x] Request new subscription
- [x] View subscription history
- [x] Deactivate subscription

## Common Issues

### Issue: "Network Error" or "CORS Error"

**Solution**: 
1. Make sure backend is running on `http://localhost:8080`
2. Check backend CORS configuration allows `http://localhost:3000`
3. Check browser console for detailed error

### Issue: "401 Unauthorized"

**Solution**:
1. Token might have expired - logout and login again
2. Check if token is being sent in Authorization header
3. Verify backend JWT secret matches

### Issue: "Cannot connect to API"

**Solution**:
1. Verify backend is running: `curl http://localhost:8080/api/admin/login`
2. Check Vite proxy configuration in `vite.config.ts`
3. Try accessing API directly in browser

### Issue: "Page not found" after login

**Solution**:
1. Clear browser storage (localStorage)
2. Check React Router configuration
3. Verify role-based routing

## Testing Checklist

### Admin Flow
- [ ] Login as admin
- [ ] View dashboard statistics
- [ ] Create a subscription pack
- [ ] Edit a subscription pack
- [ ] Create a customer
- [ ] View all customers
- [ ] View all subscriptions
- [ ] Approve a subscription request
- [ ] Assign subscription to customer

### Customer Flow
- [ ] Sign up as new customer
- [ ] Login as customer
- [ ] View current subscription (if none, should show "No Active Subscription")
- [ ] Request a new subscription
- [ ] View subscription history
- [ ] Deactivate subscription (if active)

### Integration Testing
- [ ] Admin creates pack → Customer can request it
- [ ] Customer requests subscription → Admin can see it
- [ ] Admin approves → Subscription status changes
- [ ] Customer deactivates → Status changes to inactive

## Browser Compatibility

- Chrome (recommended)
- Firefox
- Safari
- Edge

## Development Tips

1. **Hot Reload**: Changes are automatically reflected
2. **React DevTools**: Install browser extension for debugging
3. **Network Tab**: Check API requests/responses
4. **Console**: Check for errors and warnings

## Production Build

```bash
npm run build
npm run preview
```

This will create an optimized production build and serve it locally for testing.

## Next Steps

1. Add more error handling
2. Add loading states
3. Add form validation
4. Add unit tests
5. Add E2E tests with Cypress/Playwright
