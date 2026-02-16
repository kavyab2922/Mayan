# Mayan – Property & Service Booking Platform (Spring Boot)

Mayan is a backend application built using Spring Boot that provides APIs for
property booking, service provider management, user authentication, reviews,
notifications, analytics, and system configuration.

The project is designed as a scalable platform for booking venues and services
such as hotels, function halls, photographers, decorators, catering, etc.

------------------------------------------------------------

Tech Stack

- Java 17
- Spring Boot
- Spring Security (JWT + Basic)
- Spring Data JPA
- MySQL
- Maven
- Postman (API Testing)

------------------------------------------------------------

Core Features

1. Authentication & Users
- User registration and login
- Password encryption using BCrypt
- JWT token generation
- Role-based access (extendable)

2. Property Management
- Property types (hotel, hall, resort, homestay, etc.)
- Property CRUD
- Amenities mapping
- Rooms and availability calendar
- Property media (images/videos)

3. Service Providers
- Categories (photography, catering, DJ, etc.)
- Provider profiles
- Packages and pricing
- Menus for catering
- Availability calendar

4. Booking Management
- Property bookings
- Service bookings
- Combined bookings
- Booking services and catering items
- Status tracking

5. Reviews & Ratings
- Property and service reviews
- Rating metrics
- Owner responses
- Review media

6. Notifications
- In-app notifications
- Mark as read
- Booking and payment alerts

7. Analytics & Revenue
- Daily revenue tracking
- Booking counts
- Refund tracking
- Platform commission metrics

8. System Configuration
- Platform settings (GST, commission, limits, etc.)
- Public and private settings
- CRUD APIs

------------------------------------------------------------

Project Structure

src/main/java/com/example/Mayan

- config
  - SecurityConfig
- controller
  - AuthController
  - PropertyController
  - ServiceProviderController
  - BookingController
  - ReviewController
  - NotificationController
  - SystemSettingController
  - RevenueController
- service
  - AuthService
  - PropertyService
  - ServiceProviderService
  - BookingService
  - ReviewService
  - NotificationService
  - SystemSettingService
  - RevenueService
- repository
  - All JPA repositories
- entity
  - Users, Properties, Providers, Bookings, Reviews, Notifications, Settings, etc.
- security
  - JwtService

------------------------------------------------------------

How to Run

1. Install Java 17
2. Install Maven
3. Configure MySQL database in application.properties
4. Open terminal in project root
5. Run:

   mvn clean install
   mvn spring-boot:run

Server runs on:
http://localhost:8080

------------------------------------------------------------

API Testing

Use Postman.

Authentication
- POST /auth/register
- POST /auth/login

Properties
- POST /properties
- GET /properties
- PUT /properties/{id}
- DELETE /properties/{id}

Service Providers
- POST /providers
- GET /providers

Bookings
- POST /bookings
- GET /bookings

Reviews
- POST /reviews
- GET /reviews

Notifications
- POST /notifications
- PUT /notifications/{id}/read
- GET /notifications

System Settings
- POST /settings
- PUT /settings/{id}
- GET /settings

------------------------------------------------------------

Database

MySQL is used with JPA/Hibernate.
Tables include:
users, properties, amenities, service_providers,
bookings, reviews, notifications, system_settings,
revenue_tracking and related mapping tables.

------------------------------------------------------------

Future Improvements

- Frontend UI (React/Angular)
- Payment gateway integration
- Email/SMS notifications
- Admin dashboard
- Advanced search and filters
- Role-based authorization

------------------------------------------------------------

Spring Boot Backend Project
