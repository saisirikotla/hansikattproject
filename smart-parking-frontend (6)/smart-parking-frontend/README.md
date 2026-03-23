# Smart Parking Management System — Frontend

React SPA with dark UI, charts, and full parking management features.

## Tech Stack
- React 18
- React Router v6
- Axios (API calls)
- Recharts (dashboard charts)
- Lucide React (icons)
- React Hot Toast (notifications)

## Quick Start

```bash
npm install
npm start
```
App runs at: http://localhost:3000
Backend must be running at: http://localhost:8080

## Features

### Admin
- Dashboard with live stats + charts (pie & bar)
- Parking slot CRUD with status management
- Visual parking map with floor/zone/type filters
- All bookings management (check-in / check-out)
- User management

### User
- Register / login with JWT auth
- Visual parking map (browse slots)
- Book a slot (with cost estimate preview)
- Manage bookings (check-in, check-out, cancel)
- Vehicle registration and management
- Profile editing

## Pages
| Route       | Description              | Access |
|-------------|--------------------------|--------|
| /login      | Login page               | Public |
| /register   | Registration             | Public |
| /dashboard  | Stats + charts           | All    |
| /map        | Interactive parking map  | All    |
| /slots      | Slot management          | Admin  |
| /bookings   | Booking management       | All    |
| /vehicles   | Vehicle management       | User   |
| /users      | User management          | Admin  |
| /profile    | Profile settings         | All    |
