# 🏠 Dir Blasa

### Find Your Place. Find Your Roommates.

**Dir Blasa** is a web platform designed to simplify the search for shared accommodation in Morocco. It connects people looking for a place to live with property owners offering rooms or shared housing.

Unlike traditional accommodation platforms, Dir Blasa follows a **Map-First approach**, allowing users to discover available accommodations directly on an interactive map, explore their locations, compare prices, and find places close to universities, workplaces, and public transportation.

---

## 🎯 Project Overview

Finding shared accommodation can be challenging, especially for students, interns, and professionals moving to a new city.

Dir Blasa aims to solve this problem by providing a centralized platform where users can:

- Discover available shared accommodations.
- Explore properties using an interactive map.
- Compare prices, locations, rooms, and amenities.
- Publish and manage accommodation listings.
- Send roommate requests to property owners.
- Manage their profiles and accommodation requests.

**Target market:** Morocco 🇲🇦

---

## ✨ Main Features

### 🗺️ Interactive Map & Geolocation
- Explore available accommodations on an interactive map.
- Display property locations using map markers.
- Synchronize map markers with accommodation listings.
- Search accommodations by city, neighborhood, or location.
- Calculate distances from universities, workplaces, and other points of interest.
- Group nearby markers using clustering.

### 🏡 Accommodation Management
- Create, update, and delete accommodation listings.
- Manage multiple rooms within a property.
- Set individual room prices and availability.
- Upload and manage property photos.
- Manage accommodation descriptions, amenities, and locations.
- Close listings when accommodation is fully occupied.

### 🔎 Search & Filters
- Search by city and neighborhood.
- Filter by minimum and maximum price.
- Filter by room availability.
- Filter by accommodation type.
- Search by amenities.
- Filter by distance from a selected location.
- Sort by price, distance, and publication date.

### 👤 User Management
- User registration and authentication.
- Secure login and logout.
- Profile management.
- Profile photo and personal information.
- Manage published listings.
- Track sent and received roommate requests.

### 📩 Roommate Requests
- Send accommodation requests to property owners.
- Accept or reject received requests.
- Track request statuses.
- Cancel pending requests.
- Prevent duplicate active requests for the same listing.

### 🛡️ Administration
- Manage registered users.
- Manage accommodation listings.
- Review and moderate reported content.
- Suspend or block suspicious accounts.
- Validate or reject listings.

---

## 🛠️ Technologies & Tools

### Frontend
| Technology | Purpose |
|---|---|
| Angular | Frontend framework |
| TypeScript | Programming language |
| Tailwind CSS | Styling and responsive UI |
| Leaflet | Interactive maps |
| OpenStreetMap | Map data |

### Backend
| Technology | Purpose |
|---|---|
| Java 17+ | Programming language |
| Spring Boot | Backend framework |
| Spring Web | REST API development |
| Spring Security | Authentication and authorization |
| Spring Data JPA | Database interaction |
| Hibernate | ORM |
| JWT | Token-based authentication |
| BCrypt | Password hashing |
| Swagger / OpenAPI | API documentation |

### Database & DevOps
| Technology | Purpose |
|---|---|
| PostgreSQL | Relational database |
| PostGIS | Geospatial data management |
| Docker | Application containerization |
| Git | Version control |
| GitHub | Source code management |

---

## 🏗️ Architecture

Dir Blasa follows a **Client-Server architecture** with a REST API.

```text
                 ┌─────────────────────┐
                 │      Angular        │
                 │      Frontend       │
                 └──────────┬──────────┘
                            │
                       REST API
                         JSON
                            │
                 ┌──────────▼──────────┐
                 │     Spring Boot     │
                 │       Backend       │
                 ├─────────────────────┤
                 │     Controllers     │
                 │      Services       │
                 │     Repositories    │
                 │       Security      │
                 │        DTOs         │
                 │       Mappers       │
                 └──────────┬──────────┘
                            │
                 ┌──────────▼──────────┐
                 │     PostgreSQL      │
                 │      + PostGIS      │
                 └─────────────────────┘
```

### Backend Structure

The backend uses a layered architecture to ensure separation of responsibilities and maintainability.

```text
src/main/java/org/dirblasa/
│
├── controller/
├── service/
├── repository/
├── entity/
├── dto/
├── mapper/
├── security/
├── exception/
└── config/
```

---

## 🗄️ Database Design

The main database entities include:

| Entity | Description |
|---|---|
| User | User accounts and profiles |
| Listing | Accommodation listings |
| Room | Rooms associated with a listing |
| ListingPhoto | Accommodation photos |
| RoommateRequest | Accommodation requests |
| Conversation | Conversations between users |
| Message | Messages exchanged between users |
| Favorite | Saved accommodation listings |
| Review | User reviews and ratings |
| Report | Reports concerning users or content |

**Geospatial data:** PostgreSQL with PostGIS is used to support location-based searches, distance calculations, and spatial queries.

---

## 🔐 Security

Security is handled at the backend level using Spring Security.

Main security measures:

- JWT-based authentication.
- BCrypt password hashing.
- Role-based access control.
- Request validation.
- Resource ownership verification.
- Protection of personal information.
- Restricted access to accommodation requests and conversations.
- File upload validation.
- HTTPS for production environments.

---

## 🚀 Development Roadmap

The project is organized into three development phases.

### Phase 1 — MVP
- [x] Project requirements and technical specifications.
- [ ] User registration and authentication.
- [ ] User profile management.
- [ ] Accommodation listing management.
- [ ] Room management.
- [ ] Property photo management.
- [ ] Interactive map and geolocation.
- [ ] Search and filtering system.
- [ ] Roommate requests.
- [ ] Basic administration and moderation.

### Phase 2 — Communication & Trust
- [ ] Internal messaging system.
- [ ] Favorites management.
- [ ] User reviews and ratings.
- [ ] Reporting system.
- [ ] Notifications.
- [ ] Profile verification.
- [ ] Enhanced user dashboard.

### Phase 3 — Advanced Features
- [ ] Advanced geospatial search using PostGIS.
- [ ] Search around universities and workplaces.
- [ ] Accommodation recommendations.
- [ ] Search statistics and optimization.
- [ ] Advanced notification system.

---

## 👥 User Roles

Dir Blasa supports three main actors:

| Role | Permissions |
|---|---|
| Visitor | Browse publicly available accommodation listings |
| Registered User | Manage profiles, publish listings, and send roommate requests |
| Administrator | Manage users, listings, and reported content |

A registered user can simultaneously search for accommodation and publish their own listings.

---

## 📌 Project Goals

The main objectives of Dir Blasa are:

- Centralize shared accommodation listings in Morocco.
- Make accommodation discovery easier through geolocation.
- Help users find housing within their budget.
- Improve transparency when comparing properties.
- Simplify communication between property owners and potential roommates.
- Provide a secure and user-friendly accommodation platform.

---

## 👨‍💻 Author

**Developed as part of the SIMPLON / YOUCODE training program.**

Academic Supervisor: Ms. Latifa AMOUGUAY

---

## 📄 License

This project is currently developed for educational purposes.

