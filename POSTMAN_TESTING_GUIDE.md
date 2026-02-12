# Postman API Testing Guide - License Management System

This guide will help you test all APIs step by step using Postman.

## Table of Contents
1. [Setup](#setup)
2. [Authentication APIs](#authentication-apis)
3. [Admin APIs](#admin-apis)
4. [Customer Self-Service APIs](#customer-self-service-apis)
5. [SDK APIs](#sdk-apis)

---

## Setup

### 1. Create Postman Environment

Create a new environment in Postman with these variables:

| Variable | Initial Value | Current Value |
|----------|--------------|---------------|
| `base_url` | `http://localhost:8080` | `http://localhost:8080` |
| `admin_token` | (empty) | (will be set after login) |
| `customer_token` | (empty) | (will be set after login) |
| `sdk_api_key` | (empty) | (will be set after SDK login) |
| `customer_id` | (empty) | (will be set after customer operations) |
| `pack_id` | (empty) | (will be set after pack creation) |
| `subscription_id` | (empty) | (will be set after subscription creation) |

### 2. Base URL
All requests will use: `{{base_url}}`

---

## Authentication APIs

### Step 1: Admin Login
**Endpoint:** `POST {{base_url}}/api/admin/login`

**Headers:**
```
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
  "email": "admin@example.com",
  "password": "admin123"
}
```

**Expected Response (200):**
```json
{
  "success": true,
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "email": "admin@example.com",
  "expiresIn": 86400
}
```

**Action:** Copy the `token` value and save it to `{{admin_token}}` variable.

---

### Step 2: Customer Signup
**Endpoint:** `POST {{base_url}}/api/customer/signup`

**Headers:**
```
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
  "name": "John Doe",
  "email": "john.doe@example.com",
  "password": "password123",
  "phone": "+1234567890"
}
```

**Expected Response (201):**
```json
{
  "success": true,
  "message": "Account created successfully",
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "name": "John Doe",
  "phone": "+1234567890",
  "expiresIn": 86400
}
```

**Action:** Copy the `token` value and save it to `{{customer_token}}` variable.

---

### Step 3: Customer Login
**Endpoint:** `POST {{base_url}}/api/customer/login`

**Headers:**
```
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
  "email": "john.doe@example.com",
  "password": "password123"
}
```

**Expected Response (200):**
```json
{
  "success": true,
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "name": "John Doe",
  "phone": "+1234567890",
  "expiresIn": 86400
}
```

---

## Admin APIs

All admin endpoints require the `Authorization` header with the admin token.

### Step 4: Get Admin Dashboard
**Endpoint:** `GET {{base_url}}/api/v1/admin/dashboard`

**Headers:**
```
Authorization: Bearer {{admin_token}}
```

**Expected Response (200):**
```json
{
  "success": true,
  "data": {
    "totalCustomers": 1,
    "activeSubscriptions": 0,
    "pendingRequests": 0,
    "totalRevenue": 0.00,
    "recentActivities": []
  }
}
```

---

### Step 5: List Subscription Packs
**Endpoint:** `GET {{base_url}}/api/v1/admin/subscription-packs?page=1&limit=10`

**Headers:**
```
Authorization: Bearer {{admin_token}}
```

**Expected Response (200):**
```json
{
  "success": true,
  "packs": [
    {
      "id": 1,
      "name": "Basic Plan",
      "description": "Perfect for individuals...",
      "sku": "basic-plan",
      "price": 9.99,
      "validityMonths": 1,
      "createdAt": "2024-01-15T10:00:00",
      "updatedAt": null
    }
  ],
  "pagination": {
    "page": 1,
    "limit": 10,
    "total": 10
  }
}
```

**Action:** Note a `pack_id` from the response (e.g., `1` for "basic-plan") and save to `{{pack_id}}`.

---

### Step 6: Create Subscription Pack
**Endpoint:** `POST {{base_url}}/api/v1/admin/subscription-packs`

**Headers:**
```
Authorization: Bearer {{admin_token}}
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
  "name": "Ultra Plan",
  "description": "Ultimate plan with all premium features",
  "sku": "ultra-plan",
  "price": 49.99,
  "validityMonths": 1
}
```

**Expected Response (201):**
```json
{
  "success": true,
  "pack": {
    "id": 11,
    "name": "Ultra Plan",
    "description": "Ultimate plan with all premium features",
    "sku": "ultra-plan",
    "price": 49.99,
    "validityMonths": 1,
    "createdAt": "2024-01-15T10:30:00",
    "updatedAt": null
  }
}
```

---

### Step 7: Update Subscription Pack
**Endpoint:** `PUT {{base_url}}/api/v1/admin/subscription-packs/{{pack_id}}`

**Headers:**
```
Authorization: Bearer {{admin_token}}
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
  "name": "Basic Plan Updated",
  "price": 12.99
}
```

**Expected Response (200):**
```json
{
  "success": true,
  "pack": {
    "id": 1,
    "name": "Basic Plan Updated",
    "price": 12.99,
    ...
  }
}
```

---

### Step 8: List Customers
**Endpoint:** `GET {{base_url}}/api/v1/admin/customers?page=1&limit=10`

**Headers:**
```
Authorization: Bearer {{admin_token}}
```

**Optional Query Parameters:**
- `search`: Search by name, email, or phone

**Expected Response (200):**
```json
{
  "success": true,
  "customers": [
    {
      "id": 1,
      "name": "John Doe",
      "email": "john.doe@example.com",
      "phone": "+1234567890",
      "createdAt": "2024-01-15T10:00:00",
      "updatedAt": null
    }
  ],
  "pagination": {
    "page": 1,
    "limit": 10,
    "total": 1
  }
}
```

**Action:** Note the `customer_id` (e.g., `1`) and save to `{{customer_id}}`.

---

### Step 9: Get Customer Details
**Endpoint:** `GET {{base_url}}/api/v1/admin/customers/{{customer_id}}`

**Headers:**
```
Authorization: Bearer {{admin_token}}
```

**Expected Response (200):**
```json
{
  "success": true,
  "customer": {
    "id": 1,
    "name": "John Doe",
    "email": "john.doe@example.com",
    "phone": "+1234567890",
    "createdAt": "2024-01-15T10:00:00",
    "updatedAt": null
  }
}
```

---

### Step 10: Create Customer (Admin)
**Endpoint:** `POST {{base_url}}/api/v1/admin/customers`

**Headers:**
```
Authorization: Bearer {{admin_token}}
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
  "name": "Jane Smith",
  "email": "jane.smith@example.com",
  "phone": "+1987654321"
}
```

**Expected Response (201):**
```json
{
  "success": true,
  "customer": {
    "id": 2,
    "name": "Jane Smith",
    "email": "jane.smith@example.com",
    "phone": "+1987654321",
    ...
  }
}
```

---

### Step 11: Update Customer
**Endpoint:** `PUT {{base_url}}/api/v1/admin/customers/{{customer_id}}`

**Headers:**
```
Authorization: Bearer {{admin_token}}
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
  "name": "John Doe Updated",
  "phone": "+1234567899"
}
```

**Expected Response (200):**
```json
{
  "success": true,
  "customer": {
    "id": 1,
    "name": "John Doe Updated",
    "phone": "+1234567899",
    ...
  }
}
```

---

### Step 12: List All Subscriptions
**Endpoint:** `GET {{base_url}}/api/v1/admin/subscriptions?page=1&limit=10&status=requested`

**Headers:**
```
Authorization: Bearer {{admin_token}}
```

**Query Parameters:**
- `status` (optional): `requested`, `approved`, `active`, `inactive`, `expired`

**Expected Response (200):**
```json
{
  "success": true,
  "subscriptions": [
    {
      "id": 1,
      "customerId": 1,
      "packId": 1,
      "status": "requested",
      "packName": "Basic Plan",
      "packSku": "basic-plan",
      "price": 9.99,
      "validityMonths": 1,
      ...
    }
  ],
  "pagination": {
    "page": 1,
    "limit": 10,
    "total": 1
  }
}
```

---

### Step 13: Assign Subscription to Customer
**Endpoint:** `POST {{base_url}}/api/v1/admin/customers/{{customer_id}}/assign-subscription`

**Headers:**
```
Authorization: Bearer {{admin_token}}
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
  "packId": 1
}
```

**Expected Response (200):**
```json
{
  "success": true,
  "message": "Subscription assigned successfully"
}
```

---

### Step 14: Approve Subscription Request
**Endpoint:** `POST {{base_url}}/api/v1/admin/subscriptions/{{subscription_id}}/approve`

**Headers:**
```
Authorization: Bearer {{admin_token}}
```

**Expected Response (200):**
```json
{
  "success": true,
  "message": "Subscription approved successfully"
}
```

---

### Step 15: Unassign Subscription
**Endpoint:** `DELETE {{base_url}}/api/v1/admin/customers/{{customer_id}}/subscription/{{subscription_id}}`

**Headers:**
```
Authorization: Bearer {{admin_token}}
```

**Expected Response (200):**
```json
{
  "success": true,
  "message": "Subscription unassigned successfully"
}
```

---

### Step 16: Delete Subscription Pack (Soft Delete)
**Endpoint:** `DELETE {{base_url}}/api/v1/admin/subscription-packs/{{pack_id}}`

**Headers:**
```
Authorization: Bearer {{admin_token}}
```

**Expected Response (200):**
```json
{
  "success": true,
  "message": "Subscription pack deleted successfully"
}
```

---

### Step 17: Delete Customer (Soft Delete)
**Endpoint:** `DELETE {{base_url}}/api/v1/admin/customers/{{customer_id}}`

**Headers:**
```
Authorization: Bearer {{admin_token}}
```

**Expected Response (200):**
```json
{
  "success": true,
  "message": "Customer deleted successfully"
}
```

---

## Customer Self-Service APIs

All customer endpoints require the `Authorization` header with the customer token.

### Step 18: Get Current Subscription
**Endpoint:** `GET {{base_url}}/api/v1/customer/subscription`

**Headers:**
```
Authorization: Bearer {{customer_token}}
```

**Expected Response (200):**
```json
{
  "success": true,
  "subscription": {
    "id": 1,
    "pack": {
      "name": "Basic Plan",
      "sku": "basic-plan",
      "price": 9.99,
      "validityMonths": 1
    },
    "status": "active",
    "assignedAt": "2024-01-15T10:00:00",
    "expiresAt": "2024-02-15T10:00:00",
    "isValid": true
  }
}
```

**OR Response (404) if no active subscription:**
```json
{
  "success": false,
  "message": "No active subscription found"
}
```

---

### Step 19: Request New Subscription
**Endpoint:** `POST {{base_url}}/api/v1/customer/subscription`

**Headers:**
```
Authorization: Bearer {{customer_token}}
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
  "sku": "premium-plan"
}
```

**Expected Response (201):**
```json
{
  "success": true,
  "message": "Subscription request submitted successfully",
  "subscription": {
    "id": 2,
    "status": "requested",
    "requestedAt": "2024-01-15T11:00:00"
  }
}
```

**Action:** Save the `subscription.id` to `{{subscription_id}}` for later use.

---

### Step 20: Get Subscription History
**Endpoint:** `GET {{base_url}}/api/v1/customer/subscription-history?page=1&limit=10&sort=desc`

**Headers:**
```
Authorization: Bearer {{customer_token}}
```

**Query Parameters:**
- `page`: Page number (default: 1)
- `limit`: Items per page (default: 10)
- `sort`: `asc` or `desc` (default: `desc`)

**Expected Response (200):**
```json
{
  "success": true,
  "history": [
    {
      "id": 2,
      "packName": "Premium Plan",
      "status": "requested",
      "assignedAt": null,
      "expiresAt": null
    },
    {
      "id": 1,
      "packName": "Basic Plan",
      "status": "active",
      "assignedAt": "2024-01-15T10:00:00",
      "expiresAt": "2024-02-15T10:00:00"
    }
  ],
  "pagination": {
    "page": 1,
    "limit": 10,
    "total": 2
  }
}
```

---

### Step 21: Deactivate Current Subscription
**Endpoint:** `DELETE {{base_url}}/api/v1/customer/subscription`

**Headers:**
```
Authorization: Bearer {{customer_token}}
```

**Expected Response (200):**
```json
{
  "success": true,
  "message": "Subscription deactivated successfully",
  "deactivatedAt": "2024-01-15T12:00:00"
}
```

---

## SDK APIs

### Step 22: SDK Authentication (Login)
**Endpoint:** `POST {{base_url}}/sdk/auth/login`

**Headers:**
```
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
  "email": "john.doe@example.com",
  "password": "password123"
}
```

**Expected Response (200):**
```json
{
  "success": true,
  "apiKey": "sk-sdk-1234567890abcdef",
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "name": "John Doe",
  "phone": "+1234567890",
  "expiresIn": 86400
}
```

**Action:** Copy the `apiKey` value and save it to `{{sdk_api_key}}` variable.

---

### Step 23: Get Current Subscription (SDK)
**Endpoint:** `GET {{base_url}}/sdk/v1/subscription`

**Headers:**
```
X-API-Key: {{sdk_api_key}}
```

**Expected Response (200):**
```json
{
  "success": true,
  "subscription": {
    "id": 1,
    "pack_name": "Basic Plan",
    "pack_sku": "basic-plan",
    "price": 9.99,
    "status": "active",
    "assigned_at": "2024-01-15T10:00:00",
    "expires_at": "2024-02-15T10:00:00",
    "is_valid": true
  }
}
```

---

### Step 24: Request New Subscription (SDK)
**Endpoint:** `POST {{base_url}}/sdk/v1/subscription`

**Headers:**
```
X-API-Key: {{sdk_api_key}}
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
  "pack_sku": "standard-plan"
}
```

**Expected Response (201):**
```json
{
  "success": true,
  "message": "Subscription request submitted successfully",
  "subscription": {
    "id": 3,
    "status": "requested",
    "requestedAt": "2024-01-15T13:00:00"
  }
}
```

---

### Step 25: Get Subscription History (SDK)
**Endpoint:** `GET {{base_url}}/sdk/v1/subscription-history?page=1&limit=10&sort=desc`

**Headers:**
```
X-API-Key: {{sdk_api_key}}
```

**Expected Response (200):**
```json
{
  "success": true,
  "history": [
    {
      "id": 3,
      "packName": "Standard Plan",
      "status": "requested",
      "assignedAt": null,
      "expiresAt": null
    }
  ],
  "pagination": {
    "page": 1,
    "limit": 10,
    "total": 1
  }
}
```

---

### Step 26: Deactivate Current Subscription (SDK)
**Endpoint:** `DELETE {{base_url}}/sdk/v1/subscription`

**Headers:**
```
X-API-Key: {{sdk_api_key}}
```

**Expected Response (200):**
```json
{
  "success": true,
  "message": "Subscription deactivated successfully",
  "deactivatedAt": "2024-01-15T14:00:00"
}
```

---

## Testing Tips

### 1. Error Scenarios to Test

**Invalid Credentials:**
```json
POST /api/admin/login
{
  "email": "wrong@example.com",
  "password": "wrongpassword"
}
```
Expected: `401 Unauthorized`

**Missing Token:**
```
GET /api/v1/admin/dashboard
(No Authorization header)
```
Expected: `401 Unauthorized`

**Invalid Token:**
```
GET /api/v1/admin/dashboard
Authorization: Bearer invalid_token_here
```
Expected: `401 Unauthorized`

**Customer Accessing Admin Endpoint:**
```
GET /api/v1/admin/dashboard
Authorization: Bearer {{customer_token}}
```
Expected: `403 Forbidden` (if role checking is implemented)

**Duplicate Email:**
```json
POST /api/customer/signup
{
  "name": "Test",
  "email": "john.doe@example.com",  // Already exists
  "password": "password",
  "phone": "+1234567890"
}
```
Expected: `400 Bad Request`

---

### 2. Postman Collection Setup

1. Create a new Collection named "License Management System"
2. Create folders:
   - Authentication
   - Admin APIs
   - Customer APIs
   - SDK APIs
3. Add all requests to appropriate folders
4. Set collection-level variables:
   - `base_url`: `http://localhost:8080`
5. Use environment variables for tokens and IDs

---

### 3. Pre-request Scripts (Optional)

Add this to requests that need tokens to auto-refresh:

```javascript
// Check if token exists
if (!pm.environment.get("admin_token")) {
    console.log("No admin token found. Please login first.");
}
```

---

### 4. Test Scripts (Optional)

Add assertions to verify responses:

```javascript
// Check status code
pm.test("Status code is 200", function () {
    pm.response.to.have.status(200);
});

// Check response structure
pm.test("Response has success field", function () {
    var jsonData = pm.response.json();
    pm.expect(jsonData).to.have.property('success');
});

// Save token automatically
if (pm.response.json().token) {
    pm.environment.set("admin_token", pm.response.json().token);
}
```

---

## Quick Test Flow Summary

1. ✅ Admin Login → Get `admin_token`
2. ✅ Customer Signup → Get `customer_token`
3. ✅ Get Dashboard (Admin)
4. ✅ List Subscription Packs
5. ✅ Create Subscription Pack
6. ✅ List Customers
7. ✅ Assign Subscription to Customer
8. ✅ Customer: Get Current Subscription
9. ✅ Customer: Request New Subscription
10. ✅ Admin: Approve Subscription
11. ✅ SDK: Login → Get `sdk_api_key`
12. ✅ SDK: Get Current Subscription
13. ✅ SDK: Request Subscription
14. ✅ Customer: Deactivate Subscription

---

## Troubleshooting

**Issue: 401 Unauthorized**
- Check if token is correctly set in environment variable
- Verify token hasn't expired (24 hours default)
- Ensure `Bearer ` prefix is included in Authorization header

**Issue: 404 Not Found**
- Verify the resource ID exists
- Check if resource was soft-deleted
- Ensure correct endpoint URL

**Issue: 400 Bad Request**
- Check request body JSON format
- Verify all required fields are present
- Check validation constraints (email format, price > 0, etc.)

**Issue: 500 Internal Server Error**
- Check application logs
- Verify database connection
- Ensure database schema is up to date

---

Happy Testing! 🚀
