# API test requests (Postman)

Base URL: http://localhost:8080/api/v1/theatre-bookings

| Operation | Method | URL | Expected |
|---|---|---|---|
| Add | POST | /api/v1/theatre-bookings | 201 |
| List | GET | /api/v1/theatre-bookings | 200 |
| Get by id | GET | /api/v1/theatre-bookings/1 | 200 |
| Update | PUT | /api/v1/theatre-bookings/1 | 200 |
| Cancel | DELETE | /api/v1/theatre-bookings/1 | 204 |
| Report date | GET | /api/v1/theatre-bookings/reports/date?showDate=2026-12-05 | 200 |
| Report movie | GET | /api/v1/theatre-bookings/reports/movie?movieName=leo | 200 |
| Report customer | GET | /api/v1/theatre-bookings/reports/customer?customerName=rahul | 200 |

Sample body for POST / PUT:

```json
{
  "customerName": "Rahul",
  "movieName": "Leo",
  "showDate": "2026-12-05",
  "showTime": "06:30 PM",
  "seatsBooked": 3
}
```
Response has totalAmount = 750.00 (3 x 250).

Negative tests (expect 400): seatsBooked = 0, showTime = "25:99", missing customerName.
Not found (expect 404): GET /api/v1/theatre-bookings/9999
