# 🛒 E-commerce Microservices Demo

## 📌 Project Overview

The **E-commerce Microservices** project is an academic demo system designed to demonstrate the fundamentals of **microservices architecture** using modern backend and frontend technologies. The system simulates a basic e-commerce workflow, including product management, order processing, and user interaction through a web interface.

This project was developed as a **group academic project (4 members)** and serves as a **learning-oriented microservices implementation**, focusing on service decomposition, inter-service communication, and system integration.

> ⚠️ This repository represents a demo/learning project and is not intended for production use.

---

## 🧩 System Scope

* Product Service: product CRUD, filtering by category and price, pagination, and search by name
* Order Service: order creation, order details, and order status management (NEW, PAID, SHIPPED)
* Service Discovery & Routing: Eureka Server and API Gateway
* UI: product list, order list, order detail views
* Statistics API: total orders and total revenue

---

## 🙋‍♂️ My Responsibilities

During this project, I was responsible for the following key components:

* Implemented a **microservices architecture**, enabling inter-service communication using **Feign Client**
* Took ownership of the **Order Service**, developing full CRUD APIs and core business logic
* Integrated **Redis** for cart caching, supporting add, update, remove, and retrieve cart items efficiently
* Integrated **Google OAuth2 authentication** to allow users to log in using Google accounts
* Built the **Frontend using ReactJS**, setting up the project structure and handling all API interactions via **Axios**

---

## 🛠️ Technology Stack

* **Backend:** Spring Boot, Spring Cloud (Eureka, Gateway), Feign Client
* **Frontend:** ReactJS / Thymeleaf
* **Database:** Relational Database (MySQL / PostgreSQL)
* **Caching:** Redis
* **Infrastructure:** Docker, Docker Compose

---

## 🎯 Project Purpose

* Practice designing and implementing **microservices-based systems**
* Understand service discovery, API gateway, and inter-service communication
* Apply caching and authentication mechanisms in a distributed system
* Gain experience working in a **small collaborative development team**

---

## 📄 Disclaimer

This project is an **academic demonstration**. All data and workflows are simulated and do not represent any real commercial e-commerce system.
