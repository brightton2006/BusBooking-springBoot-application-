# 🚌 Bus Booking System — Spring Boot

A full-stack Bus Booking application with **online payment integration** (Razorpay & Google Pay).

---

## 🆕 Payment Features Added

### Online Payment Methods
- **Razorpay** — Cards, UPI, Wallets, Net Banking via Razorpay Checkout SDK
- **Google Pay** — UPI via GPay (simulated; hook in real Google Pay API)
- **UPI Direct** — Any UPI app with UPI ID input
- **Debit / Credit Card** — Via Razorpay or direct card form

### Payment Flow
1. Passenger selects bus → selects seats → clicks **"Proceed to Pay"**
2. Payment modal opens with amount summary and method selector
3. Seats are reserved → Payment order is initiated (`POST /api/payments/initiate`)
4. Payment SDK launches (Razorpay) or UPI/GPay simulation runs
5. On success → `POST /api/payments/verify` records the transaction
6. **Success animation** plays with confetti 🎉

### New API Endpoints
| Method | URL | Description |
|--------|-----|-------------|
| POST | `/api/payments/initiate` | Create a payment order |
| POST | `/api/payments/verify`   | Verify & record a completed payment |
| GET  | `/api/payments`          | Admin: view all payments |

### Payment Request Bodies
**Initiate:**
```json
{ "amount": 1500, "method": "RAZORPAY", "bookingRef": "B123,B124" }
```
**Verify:**
```json
{
  "razorpayPaymentId": "pay_xxx",
  "razorpayOrderId": "order_xxx",
  "method": "RAZORPAY",
  "amount": 1500,
  "bookingRef": "B123,B124"
}
```

---

## 🔑 Razorpay Setup (Production)

1. Sign up at https://razorpay.com and get your **Key ID** and **Key Secret**
2. In `PaymentService.java`, replace `"rzp_test_BusBookingDemo"` with your real Key ID
3. In `PaymentController.java`, add HMAC-SHA256 signature verification using your Key Secret:
```java
String generatedSignature = HmacUtils.hmacSha256Hex(keySecret,
    orderId + "|" + razorpayPaymentId);
if (!generatedSignature.equals(receivedSignature)) {
    throw new RuntimeException("Payment signature mismatch!");
}
```
4. In `user.html`, replace the `key` field in Razorpay options with your live key.

---

## 🚀 Running the App

```bash
mvn spring-boot:run
```
Open http://localhost:8080

### Default Credentials
| Role  | Username | Password |
|-------|----------|----------|
| Admin | admin    | admin123 |
| User  | user1    | user123  |

---

## 🛠 Tech Stack
- **Backend**: Spring Boot 3.2, Spring Data JPA, SQLite
- **Frontend**: Thymeleaf, Vanilla JS
- **Payment**: Razorpay Checkout SDK (drop-in UI)
- **Database**: SQLite (auto-created on startup)

## 📁 Project Structure
```
src/main/
├── java/com/busbooking/
│   ├── controller/   — REST controllers (Auth, Bus, Booking, Payment, Page)
│   ├── services/     — Business logic
│   ├── models/       — JPA entities (User, Bus, Booking, PaymentRecord)
│   ├── repository/   — Spring Data repositories
│   ├── exception/    — Global exception handling
│   ├── interfaces/   — Payment interface
│   ├── threads/      — PaymentThread (async simulation)
│   └── utils/        — Validator
└── resources/
    └── templates/
        ├── index.html  — Login page
        ├── user.html   — User dashboard + payment UI
        └── admin.html  — Admin dashboard
```
