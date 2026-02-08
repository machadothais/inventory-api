📦 Manufacturing Inventory System

FullStack web application to manage products, raw materials, and production planning for a manufacturing industry.

The system calculates which products can be produced based on available raw materials and prioritizes higher-value products.

🚀 Tech Stack
Backend

Java 21

Quarkus

Hibernate ORM with Panache

Flyway (database migrations)

PostgreSQL

Docker

REST API

Swagger / OpenAPI

Frontend

React

Axios

Vite

Responsive UI

Testing

Cypress (End-to-End testing)

✨ Features
✅ Product Management

Create, update, delete and list products

Fields:

Code (unique)

Name

Price

✅ Raw Material Management

CRUD for raw materials

Fields:

Code (unique)

Name

Stock quantity

✅ Bill of Materials (BOM)

Associate raw materials to products

Define quantity required for production

Unique constraint per product/material

✅ Production Plan

Calculates how many units of each product can be produced

Based on available raw materials

Prioritizes higher-value products

Shows total production value

✅ API Documentation

Swagger UI available at:

http://localhost:8085/q/swagger-ui

🛠️ How to Run
1️⃣ Start Database (Docker)
docker-compose up -d

2️⃣ Run Backend
./mvnw quarkus:dev


Backend runs on:

http://localhost:8085

3️⃣ Run Frontend
cd inventory-web
npm install
npm run dev


Frontend runs on:

http://localhost:5173

🧪 Testing
Cypress E2E Tests

The project includes an end-to-end test validating the full flow:

Frontend → API → Database

Run Cypress
cd inventory-web
npx cypress open


Then select:

E2E Testing → happy-path.cy.js


This test validates:

✅ Product creation
✅ Listing
✅ Full frontend-backend integration

🗄️ Database

Managed via Flyway migrations:

src/main/resources/db/migration


Tables:

product

raw_material

product_bom

📐 Architecture
React (Frontend)
      ↓
Quarkus REST API
      ↓
PostgreSQL


Separation between frontend and backend follows REST API best practices.

🎯 Design Decisions

Prioritized clean architecture and readability

Database constraints ensure data integrity

Flyway used for versioned schema control

Docker ensures reproducible environment

Cypress validates real user flows

📌 Possible Improvements

Authentication / authorization

Advanced production optimization algorithms

Dashboard with charts

CI/CD pipeline

👩‍💻 Author

Developed by Tatiane Fernanda Machado

FullStack Developer
Focused on modern Java + React ecosystem

🏁 Final Notes

This project was built as a practical FullStack challenge focusing on:

Clean backend architecture

Solid database design

Functional and responsive frontend

End-to-end testing