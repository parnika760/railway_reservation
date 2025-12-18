# Railway Reservation System

A full-stack Railway Reservation System with clear separation between Admin and User roles.

## Tech Stack

- **Frontend**: HTML, CSS, JavaScript with Bootstrap
- **Backend**: Java (Spring Boot)
- **Database**: MySQL
- **Security**: Spring Security with JWT

## Features

### User Module
- Search trains by source and destination
- Book train tickets with automatic seat allocation
- Cancel tickets with automatic seat release
- View current and past bookings with PNR
- View seat availability before booking
- Payment history (Paid/Refunded status)
- User profile page

### Admin Module
- View all registered users
- View user booking history by clicking on username
- View booking and payment details of users
- Cannot book or cancel tickets

### Authentication
- Login and Registration system
- Role-based access control (Admin vs User)
- Secure JWT-based authentication

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- Modern web browser

## Setup Instructions

### 1. Database Setup
```sql
-- Create database (automatically created by application)
-- Or run the schema.sql file provided in src/main/resources/db/

-- Update database credentials in application.properties if needed
```

### 2. Backend Setup
```bash
# Navigate to project directory
cd miniproj

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

### 3. Frontend Access
Open your browser and navigate to:
- Login: `http://localhost:8080/index.html`
- Or directly access: `http://localhost:8080/login.html`

## Default Credentials

### Admin Account
- Username: `admin@railway.com`
- Password: `admin123`

### Test User Account
- Username: `user@railway.com`
- Password: `user123`

## Project Structure

```
miniproj/
├── src/
│   ├── main/
│   │   ├── java/com/railway/
│   │   │   ├── RailwayReservationApplication.java
│   │   │   ├── config/          # Security & Configuration
│   │   │   ├── controller/      # REST Controllers
│   │   │   ├── model/           # Entity Classes
│   │   │   ├── repository/      # Data Access Layer
│   │   │   ├── service/         # Business Logic
│   │   │   ├── dto/             # Data Transfer Objects
│   │   │   └── exception/       # Custom Exceptions
│   │   └── resources/
│   │       ├── static/          # HTML, CSS, JS files
│   │       ├── db/              # SQL Schema
│   │       └── application.properties
│   └── test/                    # Test files
├── pom.xml
└── README.md
```

## Database Schema

### Tables
1. **users** - User account information with role
2. **trains** - Train details (number, name, source, destination, seats)
3. **bookings** - Booking records with PNR
4. **payments** - Payment transactions
5. **seats** - Seat allocation and availability

## API Endpoints

### Authentication
- `POST /api/auth/register` - User registration
- `POST /api/auth/login` - User login

### User Operations
- `GET /api/trains/search` - Search trains
- `POST /api/bookings/book` - Book ticket
- `DELETE /api/bookings/cancel/{id}` - Cancel booking
- `GET /api/bookings/user` - View user bookings
- `GET /api/payments/user` - View payment history
- `GET /api/users/profile` - View profile

### Admin Operations
- `GET /api/admin/users` - View all users
- `GET /api/admin/users/{id}/bookings` - View user bookings
- `GET /api/admin/bookings` - View all bookings
- `GET /api/admin/payments` - View all payments

## Usage Guide

### For Users
1. Register a new account or login
2. Search for trains by entering source and destination
3. View seat availability for selected train
4. Book tickets (automatic seat allocation and PNR generation)
5. View bookings and payment history
6. Cancel tickets if needed (automatic refund processing)

### For Admins
1. Login with admin credentials
2. View dashboard with user statistics
3. Click on any user to see their booking history
4. Monitor all bookings and payments
5. Access user management features

## Security Features

- Password encryption using BCrypt
- JWT-based authentication
- Role-based access control
- Session management
- CSRF protection

## Support

For issues or questions, please create an issue in the project repository.

## License

This project is for educational purposes.
