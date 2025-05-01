# **Progress Report - [Ticketio]**

## **1. Current Progress ⏳**
📌 **Current Status** :
- [x] Project initialization  
- [x] Environment setup  
- [x] Database connection  
- [x] JPA & Servlets implementation  
- [x] REST API development  
- [x] Testing and validation


📢 **Progress Details** :    
> We have completed the backend development, including database integration, JPA configuration, and RESTful API implementation. Our project is fully dockerized for easy setup and deployment in development environments. The API endpoints are properly tested and documented with OpenAPI/Swagger. As this is a school project, we will not be deploying to a production environment.
> ***Updated : 30/04/2025 (11:59PM)***
---

## **2. Working Features and Issues ⚙️**

  ✅ **What works** :
- **JPA & Database Management:**  
  - All **JPA entities** are correctly set up with proper relationships.  
  - **Inheritance is implemented for tickets** with different strategies tested.   
  - The **MySQL database** is successfully connected and operational.  
  - A **service class** is implemented to initialize and populate the database.  

- **Queries & Transactions:**  
  - Successful execution of **CRUD operations**, **named queries**, and **Criteria Queries**.  

- **Servlets Integration:**  
  - **Functional servlets** allow **data insertion and retrieval** through **DAO**.  
  - **HTML forms** are connected to servlets, enabling data submission and display.  
  - **Jetty server** is configured and running correctly.  

- **API documentation:**  
  - **Swagger/OpenAPI** has been integrated successfully (http://0.0.0.0:8081/openapi.json).   

- **REST API is implemented:**
  - JPA services are exposed via REST with JAX-RS
  - Authentication system with login endpoint
  - All endpoints **have been tested with Insomnia**
  - Unit tests provide comprehensive coverage of API functionality
  - DTOs are used for data transfer between layers

### 💡 **Challenges and Solutions**  

During the development process, we mainly encountered configuration-related issues rather than implementation problems. The main challenges were:  

- **Machine configuration issues** 🖥️  
  - We faced some difficulties setting up our development environments due to system-specific configurations.  
  - **Solution:** We resolved these issues by completely dockerizing our app. The process to launch the project is now streamlined and consistent across different environments.

- **Unavailable university database link** ❌  
  - The provided link (`http://anteros.istic.univ-rennes1.fr`) was not accessible, preventing us from connecting to the university's MySQL database.  
  - **Solution:** As a workaround, we decided to set up a **local MySQL database** to proceed with the project.

Apart from these configuration-related difficulties, the overall implementation of JPA, Servlets, and database interactions went smoothly. We successfully completed the REST API part of the project (OpenAPI documentation included), with proper DTO implementation and comprehensive testing.


---

## **3. How to Start the Project 🚀**
#### **⚠️ Prerequisites**
a) **Docker Engine 🐳**
> We use it to install and start **PhpMyAdmin**, **Java 17**, **Maven**, and **MySQL**.

b) Execute this command now: (to create a shared network for back and front)
```sh
docker network create devnetwork
```

c) **Required tools** : Web browser & VSCode (or another editor)

### **Installation and Execution**
### **1️⃣ Clone the project and go inside its folder**
```sh
git clone https://gitlab2.istic.univ-rennes1.fr/sir/ticketio_back.git

cd ticketio_back
```

### **2️⃣ Setup the environment**
> ⚠️ : These configs are optimal when using VSCode

Open the project in your VSCode
***(Choose either Process 1 or 2; not both)***

### **Process 1 (RECOMMENDED)**

> ⚠️ For this process, you need to install the [DevContainer extension](https://marketplace.visualstudio.com/items?itemName=ms-vscode-remote.remote-containers) in VSCode

```sh
# Reopen the project in the container
  - In VSCode, press 'Ctrl + Shift + P'
  - Type "Rebuild and open in Container" and select the option
  - Wait for the installation of dependencies from pom.xml (progress visible in terminal)
  # The project is now opened in the container and you can code directly inside this environment
```

### **Process 2**
> (SKIP THIS IF PROCESS 1 ALREADY DONE)

Open a terminal
```sh
# Go into the folder .devcontainter with terminal
cd .devcontainer

# Create the containers, database, and start them
docker compose up --build

# Check the name of your container
docker ps

# Go inside your container
docker exec -it [container_id_or_name] bash
# eg: docker exec -it devcontainer-workspace-1 bash

# Clean the project, install the dependencies and run tests
mvn clean install
```
###  - - - - - - - INFOS
> ℹ️ : At this step:
- Java and Maven have been incorporated into the project
- MySQL and PhpMyAdmin have been added. You can view the database (mydatabase) at: http://0.0.0.0:8082 (username: root | password: root)
- 💡 You can run the file **JpaTest.java** to insert data in the database (RECOMMENDED).
- All tests have been executed successfully.

### **3️⃣ Start the backend** 

Execute this command in your project terminal:
```sh
mvn jetty:run
# This starts the Jetty server 
```
Now, the API endpoints are accessible at http://0.0.0.0:8081.

### **4️⃣ Access the API**
- **API Documentation** : http://0.0.0.0:8081/api/
- **API Endpoints** : http://0.0.0.0:8081/api/[resource-name]
- **Authentication** : Use the login endpoint at http://0.0.0.0:8081/api/auth/login

> **Note:** This README focuses on the backend implementation. For information about the frontend application that consumes this API, please refer to the README in the frontend repository.

## **4. Conclusion**

This project has successfully implemented a backend REST API for a ticket management system using JPA, Servlets, and JAX-RS. We've created a containerized development environment for consistent setup and testing. The API provides comprehensive endpoints for managing tickets and related entities, with proper documentation via OpenAPI/Swagger and a working authentication system.

As this is a school project, deployment to a production environment was not required or implemented.

📌 **Additional Information**

👥 **Team Members** : [AGBAHOLOU Romaric Armel](https://gitlab2.istic.univ-rennes1.fr/ragbaholou), [BAH Hadja Sory Binta](https://gitlab2.istic.univ-rennes1.fr/hbah)  
👨‍🏫 **Project Supervisor** : [Chiara Relevat](https://gitlab2.istic.univ-rennes1.fr/crelevat)    
📂 **Backend Repository URL** : https://gitlab2.istic.univ-rennes1.fr/sir/ticketio_back   
📂 **Frontend Repository** : https://gitlab2.istic.univ-rennes1.fr/sir/ticketio_front   