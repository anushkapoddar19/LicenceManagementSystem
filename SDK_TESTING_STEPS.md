# SDK Testing Steps - Creating Subscriptions

Since you're getting "No active subscription found", you need to create a subscription first. Here are the steps:

## Option 1: Assign Subscription via Admin API (Recommended for Testing)

### Step 1: Get Customer ID
```
GET localhost:8080/api/v1/admin/customers
Authorization: Bearer <your_admin_token>
```

Find the customer with email "jc@gmail.com" and note their `id`.

### Step 2: Get Available Subscription Packs
```
GET localhost:8080/api/v1/admin/subscription-packs
Authorization: Bearer <your_admin_token>
```

Note a `pack_id` (e.g., 1 for "basic-plan", 2 for "standard-plan", etc.)

### Step 3: Assign Subscription to Customer
```
POST localhost:8080/api/v1/admin/customers/{customer_id}/assign-subscription
Authorization: Bearer <your_admin_token>
Content-Type: application/json

{
  "packId": 1
}
```

**Example:**
```
POST localhost:8080/api/v1/admin/customers/2/assign-subscription
Authorization: Bearer <your_admin_token>
Content-Type: application/json

{
  "packId": 1
}
```

**Expected Response:**
```json
{
  "success": true,
  "message": "Subscription assigned successfully"
}
```

### Step 4: Test SDK Get Subscription Again
```
GET localhost:8080/sdk/v1/subscription
X-API-Key: sk-sdk-a4rhXW5MOP88vyH-3QNh9B7uD3JN5dIsmISlT3xuGzk
```

You should now get:
```json
{
  "success": true,
  "subscription": {
    "id": 1,
    "pack_name": "Basic Plan",
    "pack_sku": "basic-plan",
    "price": 9.99,
    "status": "active",
    "assigned_at": "2026-01-21T...",
    "expires_at": "2026-02-21T...",
    "is_valid": true
  }
}
```

---

## Option 2: Request Subscription via SDK API

### Step 1: Request Subscription
```
POST localhost:8080/sdk/v1/subscription
X-API-Key: sk-sdk-a4rhXW5MOP88vyH-3QNh9B7uD3JN5dIsmISlT3xuGzk
Content-Type: application/json

{
  "pack_sku": "basic-plan"
}
```

**Expected Response:**
```json
{
  "success": true,
  "message": "Subscription request submitted successfully",
  "subscription": {
    "id": 1,
    "status": "requested",
    "requestedAt": "2026-01-21T..."
  }
}
```

### Step 2: Approve Subscription via Admin API
```
POST localhost:8080/api/v1/admin/subscriptions/{subscription_id}/approve
Authorization: Bearer <your_admin_token>
```

**Note:** After approval, you still need to assign it. The subscription will be in "approved" status, not "active" yet.

### Step 3: Assign Subscription (if needed)
If the subscription is only "approved" and not "active", assign it:
```
POST localhost:8080/api/v1/admin/customers/{customer_id}/assign-subscription
Authorization: Bearer <your_admin_token>
Content-Type: application/json

{
  "packId": 1
}
```

---

## Option 3: Request via Customer API (Frontend)

### Step 1: Customer Login (if you have customer JWT token)
```
POST localhost:8080/api/customer/login
Content-Type: application/json

{
  "email": "jc@gmail.com",
  "password": "jcgmail"
}
```

Save the `token` from response.

### Step 2: Request Subscription
```
POST localhost:8080/api/v1/customer/subscription
Authorization: Bearer <customer_token>
Content-Type: application/json

{
  "sku": "basic-plan"
}
```

### Step 3: Approve and Assign (via Admin API)
Same as Option 2, Steps 2-3.

---

## Quick Test Flow Summary

1. ✅ SDK Login → Got API Key
2. ✅ SDK Get Subscription → "No active subscription found" (expected)
3. ⏭️ **Assign subscription via Admin API** ← You are here
4. ⏭️ SDK Get Subscription → Should return active subscription
5. ⏭️ Test other SDK endpoints

---

## Troubleshooting

**If you get "Customer already has an active subscription":**
- The customer already has an active subscription
- Check via: `GET /api/v1/admin/subscriptions?status=active`
- Or deactivate existing one first

**If you get "Subscription pack not found":**
- Verify the pack_id exists
- List packs: `GET /api/v1/admin/subscription-packs`

**If you get 403 Forbidden:**
- Check your admin token is valid
- Re-login if token expired
