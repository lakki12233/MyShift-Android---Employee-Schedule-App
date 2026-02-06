# MyShift API Documentation

## Overview

This document describes the REST API endpoints expected by the MyShift Android application.

## Base URL

```
https://api.myshift.example.com/v1/
```

## Authentication

*Note: Authentication is not implemented in the current demo version. In production, use Bearer token authentication.*

```
Authorization: Bearer <token>
```

## Endpoints

### 1. Get Employee Schedule

Retrieve an employee's schedule for a specific week.

**Endpoint:** `GET /schedules/{employeeId}`

**Parameters:**
- `employeeId` (path): Employee identifier (string)
- `week_start` (query): Start date of the week in YYYY-MM-DD format

**Request Example:**
```
GET /schedules/EMP001?week_start=2026-02-10
```

**Response Example:**
```json
{
  "employee_id": "EMP001",
  "week_start": "2026-02-10",
  "week_end": "2026-02-16",
  "shifts": [
    {
      "id": "SHIFT001",
      "employee_id": "EMP001",
      "employee_name": "John Doe",
      "date": "2026-02-10",
      "start_time": "09:00",
      "end_time": "17:00",
      "position": "Cashier",
      "location": "Store #123",
      "status": "scheduled"
    },
    {
      "id": "SHIFT002",
      "employee_id": "EMP001",
      "employee_name": "John Doe",
      "date": "2026-02-11",
      "start_time": "10:00",
      "end_time": "18:00",
      "position": "Sales Associate",
      "location": "Store #123",
      "status": "scheduled"
    }
  ]
}
```

**Status Codes:**
- `200 OK`: Schedule retrieved successfully
- `404 Not Found`: Employee not found
- `500 Internal Server Error`: Server error

---

### 2. Submit Shift Change Request

Submit a request to change, swap, or get coverage for a shift.

**Endpoint:** `POST /shift-requests`

**Request Body:**
```json
{
  "shift_id": "SHIFT001",
  "employee_id": "EMP001",
  "reason": "Personal emergency - need to leave early",
  "new_date": "2026-02-11",
  "new_start_time": "09:00",
  "new_end_time": "15:00",
  "request_type": "time_change"
}
```

**Request Type Values:**
- `swap`: Exchange shifts with another employee
- `cover`: Request someone to cover the shift
- `time_change`: Request to change shift timing

**Response Example:**
```json
{
  "request_id": "REQ001",
  "status": "pending",
  "message": "Your shift change request has been submitted successfully. A manager will review it shortly."
}
```

**Status Values:**
- `pending`: Awaiting manager approval
- `approved`: Request has been approved
- `denied`: Request has been denied

**Status Codes:**
- `201 Created`: Request submitted successfully
- `400 Bad Request`: Invalid request data
- `404 Not Found`: Shift not found
- `500 Internal Server Error`: Server error

---

### 3. Get Shift Change Requests

Retrieve all shift change requests for an employee.

**Endpoint:** `GET /shift-requests/{employeeId}`

**Parameters:**
- `employeeId` (path): Employee identifier (string)

**Request Example:**
```
GET /shift-requests/EMP001
```

**Response Example:**
```json
[
  {
    "request_id": "REQ001",
    "status": "pending",
    "message": "Awaiting manager approval"
  },
  {
    "request_id": "REQ002",
    "status": "approved",
    "message": "Your shift change has been approved"
  },
  {
    "request_id": "REQ003",
    "status": "denied",
    "message": "Shift change denied - insufficient coverage"
  }
]
```

**Status Codes:**
- `200 OK`: Requests retrieved successfully
- `404 Not Found`: Employee not found
- `500 Internal Server Error`: Server error

---

## Data Models

### Schedule
```kotlin
data class Schedule(
    val employee_id: String,
    val week_start: String,      // YYYY-MM-DD
    val week_end: String,        // YYYY-MM-DD
    val shifts: List<Shift>
)
```

### Shift
```kotlin
data class Shift(
    val id: String,
    val employee_id: String,
    val employee_name: String,
    val date: String,            // YYYY-MM-DD
    val start_time: String,      // HH:mm (24-hour)
    val end_time: String,        // HH:mm (24-hour)
    val position: String,
    val location: String,
    val status: String           // "scheduled", "completed", "cancelled"
)
```

### ShiftChangeRequest
```kotlin
data class ShiftChangeRequest(
    val shift_id: String,
    val employee_id: String,
    val reason: String,
    val new_date: String?,       // Optional: YYYY-MM-DD
    val new_start_time: String?, // Optional: HH:mm
    val new_end_time: String?,   // Optional: HH:mm
    val request_type: String     // "swap", "cover", "time_change"
)
```

### ShiftChangeResponse
```kotlin
data class ShiftChangeResponse(
    val request_id: String,
    val status: String,          // "pending", "approved", "denied"
    val message: String
)
```

---

## Error Handling

All error responses follow this format:

```json
{
  "error": {
    "code": "ERROR_CODE",
    "message": "Human-readable error message",
    "details": "Additional error details (optional)"
  }
}
```

**Common Error Codes:**
- `INVALID_REQUEST`: Request data is invalid
- `NOT_FOUND`: Resource not found
- `UNAUTHORIZED`: Authentication required
- `FORBIDDEN`: Insufficient permissions
- `SERVER_ERROR`: Internal server error

---

## Rate Limiting

*Note: Rate limiting should be implemented in production.*

Suggested limits:
- 100 requests per minute per user
- 1000 requests per hour per user

Rate limit headers:
```
X-RateLimit-Limit: 100
X-RateLimit-Remaining: 95
X-RateLimit-Reset: 1612345678
```

---

## Testing

### Mock Server

For testing, you can use tools like:
- [Mockoon](https://mockoon.com/)
- [JSON Server](https://github.com/typicode/json-server)
- [Postman Mock Server](https://www.postman.com/features/mock-api/)

### Sample Data

Create a `db.json` file for JSON Server:

```json
{
  "schedules": [
    {
      "employee_id": "EMP001",
      "week_start": "2026-02-10",
      "week_end": "2026-02-16",
      "shifts": [...]
    }
  ],
  "shift-requests": [
    {
      "request_id": "REQ001",
      "status": "pending",
      "message": "Awaiting approval"
    }
  ]
}
```

Run mock server:
```bash
json-server --watch db.json --port 8080
```

Update BASE_URL in RetrofitClient.kt:
```kotlin
private const val BASE_URL = "http://10.0.2.2:8080/" // Android emulator
// or
private const val BASE_URL = "http://localhost:8080/" // Physical device on same network
```

---

## Security Considerations

For production implementation:

1. **HTTPS Only**: All API calls must use HTTPS
2. **Authentication**: Implement JWT or OAuth 2.0
3. **Input Validation**: Validate all input data server-side
4. **Rate Limiting**: Prevent abuse
5. **CORS**: Configure properly for web clients
6. **API Keys**: Use for service-to-service communication
7. **Logging**: Log all API access for audit trails

---

## Versioning

API version is included in the URL: `/v1/`

Breaking changes require a new version: `/v2/`

---

## Support

For API issues or questions:
- Email: api-support@myshift.example.com
- Documentation: https://docs.myshift.example.com

---

**Last Updated**: February 2026  
**API Version**: 1.0
