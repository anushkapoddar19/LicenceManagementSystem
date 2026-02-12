# Complete Testing Guide - Step by Step

## ✅ Step 1: Admin Dashboard (Already Done!)

You're already here! The dashboard shows:
- Total Customers
- Active Subscriptions  
- Pending Requests
- Total Revenue
- Recent Activities

**Status:** ✅ Working

---

## 📦 Step 2: Test Subscription Pack Management

### 2.1 View Subscription Packs
1. Click **"Subscription Packs"** in the top navigation
2. You should see a list of subscription packs (from dummy data)
3. Each pack shows: Name, Description, SKU, Price, Validity

**Expected:** List of packs displayed ✅

### 2.2 Create a New Subscription Pack
1. Click the **"Add Pack"** button (top right)
2. Fill in the form:
   - **Name:** `Ultra Premium Plan`
   - **Description:** `Ultimate plan with all features and priority support`
   - **SKU:** `ultra-premium-plan`
   - **Price:** `49.99`
   - **Validity Months:** `1`
3. Click **"Create"**

**Expected:** 
- Success toast notification
- New pack appears in the list ✅

### 2.3 Edit a Subscription Pack
1. Find any pack in the list
2. Click the **Edit icon** (pencil) next to it
3. Change the price to `59.99`
4. Click **"Update"**

**Expected:**
- Success notification
- Price updated in the list ✅

### 2.4 Delete a Subscription Pack
1. Find a pack you created (not needed for testing)
2. Click the **Delete icon** (trash) next to it
3. Confirm deletion

**Expected:**
- Success notification
- Pack removed from list ✅

---

## 👥 Step 3: Test Customer Management

### 3.1 View Customers
1. Click **"Customers"** in the navigation
2. You should see a list of customers
3. Each customer shows: Name, Email, Phone

**Expected:** List of customers displayed ✅

### 3.2 Search Customers
1. In the Customers page, use the **search box**
2. Type part of a customer name or email
3. Results should filter automatically

**Expected:** Filtered results based on search ✅

### 3.3 Create a New Customer
1. Click **"Add Customer"** button
2. Fill in the form:
   - **Name:** `Test Customer`
   - **Email:** `test.customer@example.com`
   - **Phone:** `+1234567890`
3. Click **"Create"**

**Expected:**
- Success notification
- New customer appears in the list ✅

### 3.4 Edit a Customer
1. Find a customer in the list
2. Click the **Edit icon** (pencil)
3. Change the name to `Updated Customer Name`
4. Click **"Update"**

**Expected:**
- Success notification
- Name updated in the list ✅

### 3.5 Delete a Customer
1. Find a customer you created
2. Click the **Delete icon** (trash)
3. Confirm deletion

**Expected:**
- Success notification
- Customer removed from list ✅

---

## 📋 Step 4: Test Subscription Management

### 4.1 View All Subscriptions
1. Click **"Subscriptions"** in the navigation
2. You should see all subscriptions
3. Each subscription shows: Pack Name, Customer ID, Status, Price

**Expected:** List of subscriptions displayed ✅

### 4.2 Filter Subscriptions by Status
1. In the Subscriptions page, use the **status dropdown**
2. Select **"requested"**
3. Only requested subscriptions should show
4. Try other statuses: **"active"**, **"approved"**, etc.

**Expected:** Filtered results based on status ✅

### 4.3 Approve a Subscription Request
1. Filter by **"requested"** status
2. Find a subscription with "requested" status
3. Click the **"Approve"** button
4. The status should change

**Expected:**
- Success notification
- Status changes to "approved" ✅

---

## 🔄 Step 5: Test Customer Workflow

### 5.1 Logout as Admin
1. Click **"Logout"** in the top right corner
2. You should be redirected to the login page

**Expected:** Redirected to login page ✅

### 5.2 Sign Up as New Customer
1. On the login page, click **"Sign up"** link
2. Fill in the form:
   - **Name:** `John Customer`
   - **Email:** `john.customer@example.com`
   - **Password:** `password123`
   - **Phone:** `+1987654321`
3. Click **"Sign up"**

**Expected:**
- Success notification
- Automatically logged in
- Redirected to customer subscription page ✅

### 5.3 View Current Subscription (No Subscription)
1. After signup, you should see **"No Active Subscription"**
2. A **"Request Subscription"** button should be visible

**Expected:** "No Active Subscription" message displayed ✅

### 5.4 Request a Subscription
1. Click **"Request Subscription"** button
2. A modal should open with available subscription packs
3. Click on a pack (e.g., **"Basic Plan"**)

**Expected:**
- Success notification
- Subscription request submitted
- Status: "requested" ✅

### 5.5 View Subscription History
1. Click **"Dashboard"** in the customer navigation
2. You should see your subscription history
3. The requested subscription should appear

**Expected:** Subscription history displayed with your request ✅

---

## 🔄 Step 6: Test Full Integration Workflow

### 6.1 Login as Admin Again
1. Logout from customer account
2. Login as admin:
   - Email: `admin@gmail.com`
   - Password: `defaultPassword123`

**Expected:** Admin dashboard loads ✅

### 6.2 Assign Subscription to Customer
1. Go to **"Customers"** page
2. Find the customer you just created (`john.customer@example.com`)
3. Note the customer ID (or remember the email)
4. Go to **"Subscriptions"** page
5. Find the subscription request from that customer
6. Click **"Approve"** if it's still requested
7. To assign directly, you'll need to use the API or create a button for this

**Alternative: Use API to assign:**
```powershell
# Get customer ID first from Customers page, then:
# POST http://localhost:8080/api/v1/admin/customers/{customer_id}/assign-subscription
# Body: {"packId": 1}
```

### 6.3 Login as Customer and Verify
1. Logout as admin
2. Login as the customer you just assigned subscription to
3. Go to **"My Subscription"** page
4. You should now see an **active subscription**

**Expected:**
- Subscription details displayed
- Status: "active"
- Expiration date shown
- "Deactivate Subscription" button available ✅

### 6.4 Deactivate Subscription (Customer)
1. While logged in as customer
2. On the subscription page, click **"Deactivate Subscription"**
3. Confirm the action

**Expected:**
- Success notification
- Subscription status changes to "inactive" ✅

---

## 🧪 Step 7: Test Edge Cases and Error Scenarios

### 7.1 Test Duplicate Email Signup
1. Try to sign up with an email that already exists
2. Should show an error message

**Expected:** Error: "Email already exists" ✅

### 7.2 Test Invalid Login
1. Try logging in with wrong password
2. Should show error message

**Expected:** Error: "Invalid credentials" ✅

### 7.3 Test Requesting Subscription When Active Exists
1. As a customer with an active subscription
2. Try to request a new subscription
3. Should show error

**Expected:** Error: "Customer already has an active subscription" ✅

### 7.4 Test Token Expiration (Optional)
1. Wait for token to expire (24 hours) or manually clear localStorage
2. Try to access a protected page
3. Should redirect to login

**Expected:** Automatic redirect to login page ✅

---

## 📊 Step 8: Verify Dashboard Updates

### 8.1 Check Dashboard After Actions
1. Login as admin
2. Go to Dashboard
3. Note the numbers:
   - Total Customers
   - Active Subscriptions
   - Pending Requests

### 8.2 Perform Actions and Check Again
1. Create a new customer → Check dashboard (should increase)
2. Assign a subscription → Check dashboard (should increase)
3. Approve a request → Check dashboard (pending should decrease)

**Expected:** Dashboard numbers update correctly ✅

---

## ✅ Testing Checklist

### Admin Features
- [x] Login as admin
- [ ] View subscription packs
- [ ] Create subscription pack
- [ ] Edit subscription pack
- [ ] Delete subscription pack
- [ ] View customers
- [ ] Search customers
- [ ] Create customer
- [ ] Edit customer
- [ ] Delete customer
- [ ] View subscriptions
- [ ] Filter subscriptions by status
- [ ] Approve subscription request

### Customer Features
- [ ] Sign up as new customer
- [ ] Login as customer
- [ ] View current subscription (none)
- [ ] Request new subscription
- [ ] View subscription history
- [ ] View active subscription (after assignment)
- [ ] Deactivate subscription

### Integration
- [ ] Admin assigns subscription → Customer sees it
- [ ] Customer requests → Admin sees it
- [ ] Admin approves → Customer sees update
- [ ] Dashboard updates correctly

---

## 🎯 Quick Test Summary

**Priority Tests:**
1. ✅ Admin Login (Done!)
2. Create Subscription Pack
3. Create Customer
4. Customer Signup
5. Customer Request Subscription
6. Admin Approve Subscription
7. Customer View Active Subscription
8. Customer Deactivate Subscription

---

## 💡 Tips

- **Keep browser console open** (F12) to see any errors
- **Check Network tab** to see API requests/responses
- **Use browser DevTools** to inspect data
- **Test on different browsers** if possible
- **Try mobile responsive** view (F12 > Toggle device toolbar)

---

## 🐛 If Something Doesn't Work

1. **Check browser console** (F12) for errors
2. **Check Network tab** for failed requests
3. **Check backend logs** for server errors
4. **Verify data in database** if needed
5. **Clear browser cache** and try again
6. **Restart both frontend and backend**

---

Happy Testing! 🚀
